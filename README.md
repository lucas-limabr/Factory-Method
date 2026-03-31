## Design pattern Factory Method


Neste repositório tem um caso de uso de uma implementação de código utlizando o padrão Factory Method. Este padrão tem como objetivo principal permitir que seja criado instâncias de diferentes classes que implementam a mesma interface e em tempo de execução, ou seja, de forma dinâmica. Para permitir isso, há um método na classe Factory que recebe uma String, esta deve corresponder exatamente com o nome de uma classe existente, a qual aquela Factory pode instanciar. Este exemplo mínimo de código para representar o padrão, consiste em uma aplicação que exemplifica este uso utilizando n gateways de pagamento

Stacks do projeto:

- Spring boot 4.0.4
- Maven
- Java 21
