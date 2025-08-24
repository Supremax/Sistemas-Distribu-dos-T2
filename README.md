1. Introdução
O trabalho atual foca na expansão do projeto anterior, abordando a
replicação de um dos microsserviços, aprimorando a escalabilidade e a tolerância a falhas do
sistema. Para isso, foi implementado o Spring Cloud Gateway, uma API Gateway integrada
ao framework Spring, e o Eureka, um serviço de descoberta desenvolvido pela Netflix,
amplamente utilizado no ecossistema Spring para registro e gerenciamento de
microsserviços. Esse trabalho também reutiliza a comunicação baseada em mensageria com o
RabbitMQ, desenvolvida no projeto anterior, oferecendo uma visão completa da evolução e
aprimoramento da arquitetura de microsserviços. Além disso, serão descritos os passos e
ferramentas que possibilitaram essa replicação, destacando sua relevância em sistemas
distribuídos e contextos onde a alta disponibilidade é essencial.

2. Eureka
O Eureka, desenvolvido pela Netflix e amplamente integrado ao ecossistema Spring,
desempenha um papel essencial na descoberta e no registro de serviços em aplicações
distribuídas. Ele permite que os microsserviços se comuniquem de forma dinâmica,
eliminando a necessidade de configurar manualmente os endereços dos serviços, promovendo
uma arquitetura mais flexível e escalável.
O funcionamento do Eureka é baseado em três componentes principais: Discovery
Client, Discovery Server e Heartbeats. O Discovery Client representa os microsserviços que
interagem com o servidor Eureka. Quando um serviço cliente é iniciado, ele registra suas
informações, como endereço IP, nome do serviço e suas funções disponíveis, no servidor
Eureka. Isso permite que outros serviços encontrem e se conectem ao cliente registrado de
forma simples e automatizada, sem a necessidade de conhecer seus endereços previamente.
Essa funcionalidade também facilita a replicação de microsserviços, já que todas as instâncias
são registradas e gerenciadas pelo Eureka.
O Discovery Server é o núcleo do Eureka, funcionando como um repositório central
de informações sobre os microsserviços registrados. Geralmente alocado na porta padrão
8761 (embora configurável), ele armazena e disponibiliza dados das instâncias registradas
para outros clientes que precisem consumi-las. Por meio desse servidor, os microsserviços
podem localizar rapidamente outros serviços, garantindo uma comunicação eficiente e fluida.
Por fim, o Eureka utiliza uma estratégia de Heartbeats para monitorar continuamente
a integridade das instâncias registradas. Os microsserviços registrados enviam mensagens
periódicas ao servidor Eureka para indicar que estão ativos. Caso uma resposta não seja
recebida dentro de um intervalo definido, o Eureka considera a instância como inativa e a
remove do registro, garantindo que apenas serviços disponíveis sejam apresentados aos
clientes. Essa funcionalidade é essencial para manter a confiabilidade e a integridade em
sistemas distribuídos, especialmente em cenários com múltiplas instâncias de microsserviços.

3. Spring Cloud Gateway
O Spring Cloud Gateway é uma API Gateway integrada ao framework Spring que
simplifica o acesso aos serviços de uma aplicação de microsserviços, consolidando todas as
requisições em um único ponto de entrada (endpoint). Em arquiteturas distribuídas, ele
funciona como um intermediário que gerencia o roteamento e outros aspectos críticos de
forma centralizada. Nesta aplicação, o Spring Cloud Gateway colabora com o Eureka para
configurar e gerenciar rotas de maneira dinâmica e eficiente.
Como cliente do servidor Eureka, o API Gateway consulta as informações de registro
das instâncias dos microsserviços. Com base nesses dados, ele configura rotas específicas que
permitem direcionar as requisições para os serviços correspondentes, simplificando o acesso
e abstraindo a complexidade da interação direta com cada serviço. Isso garante um
gerenciamento mais estruturado e seguro das interações entre os clientes e os microsserviços.
Além disso, o Spring Cloud Gateway oferece funcionalidades avançadas que ampliam
sua eficiência, como o balanceamento de carga. Esse recurso distribui as requisições de
maneira equilibrada entre as diferentes réplicas de um serviço, o que é particularmente útil
em momentos de alta demanda. O balanceamento de carga evita a sobrecarga de instâncias
específicas, melhora a capacidade de processamento e aumenta a resiliência do sistema como
um todo. Dessa forma, o Spring Cloud Gateway não apenas simplifica a gestão de
microsserviços, mas também contribui para a robustez e o desempenho do sistema
distribuído.

4. Desenvolvimento
Para o desenvolvimento deste trabalho, inicialmente foi criada uma API chamada
servicediscovery, utilizando a extensão Eureka Server. Essa API tem como função monitorar
as APIs conectadas ao Eureka Server, permitindo visualizá-las na interface acessível pelo
endereço http://localhost:8761/, sendo a porta 8761 a padrão para o Eureka.
Em seguida, foi necessário atualizar as APIs existentes do trabalho anterior, integrando a
extensão Eureka Client em cada uma delas para possibilitar a comunicação com o Eureka
Server.
Por fim, foi criada a API apigateway, utilizando as extensões Eureka Client e Reactive
Gateway. Como o próprio nome sugere, essa API atua como um gateway para as requisições
feitas pelo sistema, gerenciando a comunicação entre os clientes e as demais APIs.
Durante a execução, primeiramente iniciamos a API servicediscovery. Em seguida,
rodamos os microserviços email, user e user-cópia (sendo este uma réplica criada para fins de
teste), e, por último, a API chamada apigateway. Após a inicialização, realizamos requisições
para verificar se todas as APIs estão funcionando corretamente e integradas. Caso esteja tudo
em ordem, derrubamos um dos microserviços replicados (user-cópia) para observar como o
sistema reage a falhas. No experimento, o sistema demonstrou resiliência, adaptando-se
automaticamente e redirecionando as requisições ao microserviço restante funcional.
