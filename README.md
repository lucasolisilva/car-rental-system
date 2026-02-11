# Car Rental System 🚗

Projeto em **Java** desenvolvido para o estudo de **Interfaces e Injeção de Dependência**, simulando um sistema de locação de veículos com cálculo de faturas baseado em tempo de uso e impostos.

O sistema utiliza conceitos avançados de desacoplamento, onde o serviço de cálculo de impostos é injetado no serviço de locação, permitindo que a regra de tributação seja facilmente alterada ou expandida conforme a necessidade.

## 🛠️ Tecnologias e Conceitos

- **Interfaces**: Uso de `TaxService` para definir um contrato, permitindo baixo acoplamento.
- **Injeção de Dependência**: O serviço de imposto é passado para o serviço de aluguel via construtor.
- **Composição**: Relações robustas entre entidades como `CarRental`, `Vehicle` e `Invoice`.
- **Java Time API**: Uso de `LocalDateTime` e `Duration` para cálculos precisos de horas e dias.
- **Lógica de Negócio**: Arredondamentos inteligentes com `Math.ceil` para cobrança de frações de tempo.



## 🧠 Como Funciona

O usuário informa os dados do veículo e o período de locação (retirada e retorno). O sistema calcula a duração do aluguel e aplica a regra de preço: se a locação durar até 12 horas, a cobrança é feita por hora; caso contrário, a cobrança é feita por dia completo. Após definir o pagamento básico, o sistema utiliza um serviço de imposto específico para calcular a taxa (no caso do Brasil, 20% para valores até 100.0 e 15% acima disso) e gera uma fatura detalhada com o custo total para o cliente.