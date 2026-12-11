# Glossário e regras do domínio

Vocabulário do setor comercial de saneamento e as regras que o AquaGestão implementa. As tarifas são **fictícias**, criadas para o projeto, mas seguem a estrutura usada por companhias de saneamento brasileiras: categorias de uso, tarifa mínima e cobrança progressiva por faixas de consumo.

## Glossário

| Termo | Definição |
| --- | --- |
| **Cliente** | Pessoa física ou jurídica responsável pelo imóvel e pelo pagamento das contas. |
| **Imóvel** | Unidade atendida pela companhia (casa, loja, fábrica, prédio público). É a base de todo o faturamento. |
| **Matrícula** | Código único que identifica o imóvel no sistema. Aparece na conta e é usada no atendimento. |
| **Ligação de água** | Conexão física entre a rede de distribuição e o imóvel. |
| **Ligação de esgoto** | Conexão do imóvel com a rede coletora de esgoto. Fora do escopo do cálculo neste projeto. |
| **Hidrômetro** | Medidor de volume de água instalado na ligação. Tem número de série e quantidade de dígitos do mostrador. |
| **Leitura** | Valor registrado no mostrador do hidrômetro em uma data, em m³. |
| **Referência** | Mês e ano a que a leitura e a conta se referem (ex.: 01/2027). |
| **Consumo** | Volume de água usado no período: leitura atual menos leitura anterior, em m³. |
| **Média de consumo** | Média dos últimos 6 consumos registrados do imóvel. Usada quando não há leitura válida. |
| **Virada de hidrômetro** | Quando o mostrador passa do valor máximo e recomeça do zero (ex.: 9999 → 0000). |
| **Anormalidade de leitura** | Situação registrada pelo leiturista que impede ou põe em dúvida a leitura. |
| **Categoria** | Tipo de uso do imóvel, que define a tabela de tarifas: residencial, comercial, industrial ou pública. |
| **Economia** | Unidade de consumo dentro de um imóvel. Um prédio com 8 apartamentos e um único hidrômetro tem 8 economias. |
| **Faixa tarifária** | Intervalo de consumo com preço próprio por m³. |
| **Tarifa progressiva** | Cobrança em que cada m³ é cobrado pelo preço da faixa em que cai: quem consome mais paga mais caro pelos m³ excedentes. |
| **Tarifa mínima** | Valor fixo cobrado por economia, que cobre os primeiros 10 m³, mesmo que o consumo seja menor. |
| **Rota de leitura** | Sequência de imóveis que um leiturista percorre em campo. |
| **Grupo de faturamento** | Conjunto de rotas faturadas no mesmo ciclo e com o mesmo vencimento. |
| **Leitura e emissão simultânea** | O leiturista lê o hidrômetro, o aparelho calcula a conta e ela é entregue na hora, no imóvel. |
| **Conta** | Documento de cobrança de uma referência: consumo, valor e vencimento. |
| **Vencimento** | Data limite para pagar a conta sem acréscimos. |
| **Arrecadação** | Recebimento dos pagamentos das contas. |
| **Débito** | Conta em aberto (não paga). Contas vencidas e não pagas caracterizam inadimplência. |

## Regras do AquaGestão

### R1. Cálculo do consumo

- **Normal:** `consumo = leitura atual − leitura anterior`.
- **Virada de hidrômetro:** se a leitura atual for menor que a anterior, considera-se que o mostrador virou:
  `consumo = 10^dígitos − leitura anterior + leitura atual`
- **Sem leitura válida** (anormalidade que impede a leitura, ou hidrômetro parado): cobra-se a **média de consumo** dos últimos 6 meses, arredondada para baixo em m³ inteiros. Sem histórico, cobra-se consumo 0 (só a tarifa mínima).
- **Consumo alto:** consumo maior que **2 vezes a média** gera alerta para conferência, mas é faturado normalmente.

### R2. Anormalidades de leitura

| Código | Anormalidade | Efeito no faturamento |
| --- | --- | --- |
| 1 | Hidrômetro parado | Cobra pela média |
| 2 | Imóvel fechado | Cobra pela média |
| 3 | Hidrômetro ilegível ou quebrado | Cobra pela média |
| 4 | Acesso impedido (portão trancado, animal) | Cobra pela média |
| 5 | Vazamento visível no imóvel | Cobra pela leitura e registra alerta |

### R3. Tabela de tarifas (fictícia)

Valores em R$. A tarifa mínima cobre de 0 a 10 m³ por economia. Acima disso, cada m³ é cobrado pelo preço da sua faixa.

| Faixa (m³ por economia) | Residencial | Comercial | Industrial | Pública |
| --- | --- | --- | --- | --- |
| 0 a 10 (tarifa mínima, valor fixo) | 45,00 | 90,00 | 120,00 | 70,00 |
| 11 a 20 (por m³) | 5,50 | 9,50 | 12,00 | 8,50 |
| 21 a 30 (por m³) | 8,00 | 13,00 | 15,50 | 11,00 |
| 31 a 50 (por m³) | 11,50 | 14,50 | 17,00 | 12,00 |
| Acima de 50 (por m³) | 14,00 | 16,00 | 18,00 | 13,50 |

### R4. Cálculo do valor da conta

1. Divida o consumo do imóvel pelo número de economias: `consumo por economia = consumo / economias`.
2. Aplique a tabela da categoria ao consumo por economia: tarifa mínima, mais cada m³ excedente no preço da sua faixa.
3. Multiplique o valor encontrado pelo número de economias.
4. Arredonde o total para 2 casas decimais com arredondamento bancário (`HALF_EVEN`).

Use sempre `BigDecimal` (nunca `double`) em valores monetários. Nas divisões intermediárias, mantenha 4 casas decimais.

### R5. Vencimento

A conta de uma referência vence no **dia 10 do mês seguinte**. Exemplo: referência 01/2027 vence em 10/02/2027.

### R6. Pagamento em atraso

- **Multa:** 2% sobre o valor original da conta, cobrada uma única vez.
- **Juros:** 1% ao mês, pro rata dia: `valor original × 0,01 × dias de atraso / 30`.
- **Total:** `valor original + multa + juros`, arredondado para 2 casas (`HALF_EVEN`).
- Não se paga conta já paga.

## Exemplos calculados à mão

Estes exemplos devem virar testes automatizados nas issues #8, #9 e #30.

### Exemplo 1: consumo com virada de hidrômetro

Hidrômetro de 4 dígitos (vai até 9999). Leitura anterior: 9985. Leitura atual: 12.

`consumo = 10^4 − 9985 + 12 = 10000 − 9985 + 12 = 27 m³`

### Exemplo 2: conta residencial com 2 economias

Imóvel residencial com 2 economias e consumo de 46 m³.

1. Consumo por economia: 46 ÷ 2 = **23 m³**
2. Valor por economia:
   - 0 a 10 m³: tarifa mínima = R$ 45,00
   - 11 a 20 m³: 10 m³ × R$ 5,50 = R$ 55,00
   - 21 a 23 m³: 3 m³ × R$ 8,00 = R$ 24,00
   - Subtotal por economia: **R$ 124,00**
3. Total: R$ 124,00 × 2 = **R$ 248,00**

### Exemplo 3: conta comercial abaixo da tarifa mínima

Imóvel comercial com 1 economia e consumo de 7 m³. Total: **R$ 90,00** (só a tarifa mínima).

### Exemplo 4: conta industrial com consumo alto

Imóvel industrial com 1 economia e consumo de 60 m³.

- 0 a 10: R$ 120,00
- 11 a 20: 10 × 12,00 = R$ 120,00
- 21 a 30: 10 × 15,50 = R$ 155,00
- 31 a 50: 20 × 17,00 = R$ 340,00
- 51 a 60: 10 × 18,00 = R$ 180,00
- Total: **R$ 915,00**

### Exemplo 5: pagamento com atraso

Conta de R$ 248,00 paga com 15 dias de atraso.

- Multa: 248,00 × 0,02 = R$ 4,96
- Juros: 248,00 × 0,01 × 15 / 30 = R$ 1,24
- Total: **R$ 254,20**
