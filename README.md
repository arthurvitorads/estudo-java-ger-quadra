# Sistema de Controle de Aluguel de Quadra Esportiva

## Tabelas / Classes Identificadas

- **Cliente**: representa um cliente do sistema. Armazena nome e telefone.
- **Horario**: representa um horário disponível para aluguel. Contém descrição e valor por hora.
- **Aluguel**: representa a reserva da quadra. Contém o cliente, data, horários escolhidos e valor total.
- **SistemaQuadra**: gerencia clientes, horários e aluguéis. Faz as validações de disponibilidade e gera registros de aluguel.
- **IPrint**: interface simples para exibir dados em formato de texto.
- **Main**: simula a operação do sistema com cadastro, aluguel, tentativa de conflito e consulta.

## Regras de Negócio

- Cliente não pode ter nome vazio.
- Horário não pode ter valor negativo.
- Horário não pode ser reservado duas vezes na mesma data.
- Valor total do aluguel deve ser calculado automaticamente.
- Deve ser possível consultar aluguéis por data.

## Como usar

1. Abra o projeto em sua IDE Java.
2. Compile os arquivos dentro de `src/`.
3. Execute a classe `Main`.

## Funcionamento na classe Main

A classe `Main` faz uma simulação real do sistema:

- cadastra clientes
- cadastra horários disponíveis
- realiza um aluguel com dois horários
- tenta reservar um horário já ocupado na mesma data
- consulta os aluguéis cadastrados para um dia específico