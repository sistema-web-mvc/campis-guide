# 📍 Campis Guide — Sistema de Navegação Interna

**Sistema web de localização e navegação interna desenvolvido para facilitar a orientação de alunos, servidores e visitantes no campus do IFTM.**

---

## 📌 1. Descrição do Projeto

O **Campis Guide** é uma aplicação web desenvolvida com o objetivo de facilitar a localização de ambientes dentro do campus do Instituto Federal do Triângulo Mineiro (IFTM).

Em instituições com diversos laboratórios, salas de aula, setores administrativos e espaços de convivência, encontrar um local específico pode ser uma dificuldade, principalmente para alunos ingressantes e visitantes.

A aplicação oferece uma planta interativa do campus, permitindo consultar locais, selecionar destinos e visualizar caminhos para chegar até eles.

O sistema também conta com cadastro e leitura de QR Codes para identificar locais do campus e iniciar o processo de navegação.

### 🎯 Objetivo

Desenvolver uma solução que facilite a locomoção dentro do campus, tornando a localização de salas e outros ambientes mais simples, visual e acessível.

---

## 🛠️ 2. Funcionalidades Implementadas

- 🗺️ **Mapa do campus:** exibição da planta do campus em uma interface web.
- 🔍 **Busca de ambientes:** possibilidade de localizar salas e outros pontos de interesse.
- 🚶 **Cálculo de rotas:** cálculo de caminhos entre locais cadastrados no sistema.
- 📍 **Representação de caminhos:** utilização de pontos e coordenadas para representar os trajetos nos corredores.
- 📌 **Configuração do mapa:** cadastro e configuração das coordenadas dos locais na planta.
- 🛣️ **Configuração de corredores:** cadastro de pontos intermediários utilizados na representação das rotas.
- 📱 **QR Codes:** cadastro e identificação de códigos associados aos locais do campus.
- 👩‍🎓 **Gerenciamento de estudantes:** listagem e gerenciamento de estudantes por meio da estrutura MVC.

### Funcionalidades futuras

Algumas funcionalidades fazem parte da proposta de evolução do projeto, mas não devem ser consideradas implementadas nesta versão:

- Localização interna em tempo real por Bluetooth ou Wi-Fi.
- Navegação panorâmica semelhante ao Street View.
- Visualização tridimensional do campus.
- Filtro de rotas acessíveis por rampas e elevadores.
- Localização e busca de amigos em tempo real.

---

## 💻 3. Tecnologias Utilizadas

- **Java:** linguagem principal da aplicação.
- **Spring Boot:** estrutura para desenvolvimento do backend.
- **Spring MVC:** organização das requisições e controladores.
- **JdbcTemplate:** comunicação com o banco de dados.
- **Thymeleaf:** integração entre backend e páginas HTML.
- **HTML5:** estrutura das páginas.
- **CSS3:** estilização e organização visual.
- **JavaScript:** interações e funcionalidades da interface.
- **SQL / H2:** estruturação e armazenamento dos dados.

### Organização do projeto

A aplicação utiliza o padrão MVC, separando suas responsabilidades em:

- **Model:** representação das entidades do sistema.
- **Repository:** acesso e operações no banco de dados.
- **Service:** regras de negócio.
- **Controller:** tratamento das requisições.
- **Templates:** páginas HTML com Thymeleaf.
- **Static:** arquivos CSS, imagens e demais recursos estáticos.

---

## ⚙️ 4. Como Executar o Projeto

### Pré-requisitos

- Java JDK instalado.
- Git instalado.
- Visual Studio Code ou outra IDE compatível com Java.
- Extensões de Java e Spring Boot, caso utilize o VS Code.

### 1. Clonar o repositório

```bash
git clone https://github.com/sistema-web-mvc/campis-guide.git
```

### 2. Entrar na pasta do projeto

```bash
cd campis-guide
```

### 3. Executar a aplicação

No Windows, utilizando o Maven Wrapper:

```powershell
.\mvnw.cmd spring-boot:run
```

Em sistemas Linux ou macOS:

```bash
./mvnw spring-boot:run
```

### 4. Acessar no navegador

Após iniciar a aplicação, acesse:

```text
http://localhost:8080
```

A aplicação será executada localmente.

---

## 🌐 5. Link Online

**Repositório no GitHub:**

https://github.com/sistema-web-mvc/campis-guide

**Aplicação publicada:**

Ainda não há um endereço público de implantação confirmado. Para utilizar o sistema nesta versão, siga as instruções de execução local.

---

## 📸 6. Capturas de Tela

Adicione nesta seção imagens das principais telas da aplicação.

### Página inicial

![Página inicial](docs/screenshots/pagina-inicial.png)

### Encontrar sala

![Encontrar sala](docs/screenshots/encontrar-sala.png)

### Visualização da rota

![Visualização da rota](docs/screenshots/rota.png)

### Configuração do mapa

![Configuração do mapa](docs/screenshots/configurar-mapa.png)

### Configuração dos corredores

![Configuração dos corredores](docs/screenshots/configurar-corredores.png)

### Gerenciamento de QR Codes

![Gerenciamento de QR Codes](docs/screenshots/qrcodes.png)

> **Observação:** os caminhos acima são sugestões para organizar as capturas. Crie a pasta `docs/screenshots` e coloque nela as imagens correspondentes para que apareçam no README.

---

## 👥 7. Equipe de Desenvolvimento

- **Laila Cristina Ribeiro Alves**
- Matheus
- Lázaro
- Gabriel
- Victor

---

## 🎓 8. Considerações Finais

O Campis Guide busca oferecer uma alternativa prática para a localização e navegação em ambientes internos do campus do IFTM.

A aplicação utiliza uma planta do campus, cadastro de locais, coordenadas e caminhos para representar trajetos entre diferentes ambientes. O projeto possui possibilidade de expansão para incorporar novas tecnologias de localização interna e recursos de acessibilidade.

**Projeto desenvolvido com foco na facilidade de locomoção, organização e orientação dentro do campus IFTM.**
