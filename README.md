# Sistema de Folha de Pagamento (Java)

Aplicação em console desenvolvida em Java para simular o funcionamento de uma folha de pagamento no dia a dia. O projeto vai desde o cadastro de funcionários e gestão de cargos até o lançamento de vendas e o fechamento dos contracheques, lidando com faixas de comissão, descontos legais (INSS e IRRF) e o cálculo do salário líquido.

# O que o sistema faz
* Cadastro e gestão de funcionários: Registro de colaboradores com identificador único, CPF, data de admissão e vínculo com o respectivo cargo.

* Controle de cargos e remuneração base: Associação de cada funcionário a uma profissão e salário-base pré-definidos de forma padronizada.

* Cálculo de folha e descontos: Apuração automática do salário bruto (proventos), aplicação das deduções obrigatórias (INSS e IRRF) e fechamento do salário líquido.

# Estruturas e decisões técnicas escolhidas

* Herança e Polimorfismo: A modelagem parte de uma superclasse Funcionario que centraliza os dados comuns e define os contratos de cálculo (calcularSalarioBruto, calcularDescontos e calcularSalarioLiquido). Isso garante que diferentes perfis de remuneração respondam aos mesmos métodos, cada um com sua própria regra.

* Enum de Cargos: Em vez de criar subclasses fixas para cada profissão apenas para mudar o salário, foi utilizado um enum que encapsula o cargo e seu salário-base. Isso facilita o cadastro, evita código repetido e deixa a manutenção mais simples.

* Precisão financeira com BigDecimal: Todos os valores monetários (salários, comissões, descontos e totais) usam BigDecimal em vez de double/float, evitando erros de arredondamento de ponto flutuante comuns em cálculos financeiros.

* Datas modernas com LocalDate / LocalDateTime: A data de admissão utiliza a API moderna java.time em substituição à antiga classe Date, garantindo maior segurança, clareza e facilidade para trabalhar com datas.

* Identificadores únicos com UUID: Uso de UUID.randomUUID() para gerar IDs únicos em vez de contadores sequenciais simples, além do uso de atributos final onde os dados não devem mudar após o cadastro (imutabilidade).