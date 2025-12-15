# Instruções de Deploy Universal com Maven

Este guia explica como configurar e implantar o projeto `RestWebServer` em qualquer sistema operacional (Windows, macOS, Linux) usando o Maven.

## Pré-requisitos

1.  **Java (JDK):** Verifique se o Java está instalado.
    ```sh
    java -version
    ```

2.  **Maven:** Verifique se o Maven está instalado.
    ```sh
    mvn -version
    ```

3.  **Apache Tomcat:**
    *   Faça o download em: [https://tomcat.apache.org/](https://tomcat.apache.org/)
    *   Descompacte-o em um local de sua preferência.

## Configuração (Apenas uma vez)

### 1. Habilitar o Usuário de Deploy no Tomcat

Para que o Maven possa implantar no Tomcat, você precisa de um usuário com a permissão `manager-script`.

1.  Abra o arquivo `tomcat-users.xml` localizado na pasta `conf` do seu Tomcat.
2.  Adicione o seguinte usuário e role dentro da tag `<tomcat-users>`:

    ```xml
    <role rolename="manager-script"/>
    <user username="admin" password="password" roles="manager-script"/>
    ```
    *Você pode alterar o `username` e `password` se desejar.*

### 2. Configurar as Credenciais do Maven

O Maven precisa saber o nome de usuário e a senha que você acabou de configurar no Tomcat.

1.  Encontre o arquivo `settings.xml` do Maven. Geralmente, ele está em:
    *   **Windows:** `C:\Users\SEU_USUARIO\.m2\settings.xml`
    *   **Linux/macOS:** `/home/SEU_USUARIO/.m2/settings.xml`
    *Se o arquivo não existir, você pode criá-lo.*

2.  Adicione a configuração do servidor dentro da tag `<servers>`:

    ```xml
    <servers>
      <server>
        <id>TomcatServer</id>
        <username>admin</username>
        <password>password</password>
      </server>
    </servers>
    ```
    *O `id` (`TomcatServer`) deve corresponder ao que está no `pom.xml`. O `username` e `password` devem ser os mesmos que você configurou no `tomcat-users.xml`.*

## Como Fazer o Deploy

Com a configuração acima concluída, o deploy se torna um único comando Maven.

1.  **Inicie o Tomcat:**
    *   **Windows:** Execute `startup.bat` na pasta `bin` do Tomcat.
    *   **Linux/macOS:** Execute `startup.sh` na pasta `bin` do Tomcat.

2.  **Execute o Deploy com Maven:**
    Abra o terminal na pasta raiz do projeto (`Rest`) e execute os comandos abaixo:

    ```sh
    cd RestWebServer
    mvn tomcat7:redeploy
    ```

    Este comando irá:
    *   Compilar o projeto.
    *   Empacotar em um arquivo `.war`.
    *   Fazer o deploy (ou redeploy) no Tomcat em execução.

3.  **Acesse a Aplicação:**
    A aplicação estará disponível em:
    [http://localhost:8080/RestWebServer/](http://localhost:8080/RestWebServer/)
