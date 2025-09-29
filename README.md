# Padrão Factory Method

Este projeto foi realizado para uma atividade da disciplina DCC078 - Aspectos Avançados em Engenharia de Software, que aborda o padrão de projeto Factory Method. Nele, temos uma implementação para uma Casa de Eventos, onde diferentes tipos de Eventos podem ser agendados ou cancelados.

**Aluno**: Gabriel do Carmo Silva\
**Matrícula**: 202065030C

---
## 📁 Estrutura do Projeto

```text
padraofactorymethod/
├── src/
│   ├── main
│   │   ├── java
|   |   |  ├── casadeeventos/     # (pacote com as classes, incluindo a factory, a interface e os tipos de evento)
│   ├── test
│   │   ├── java
|   |   |  ├── casadeeventos/     # (pacote com os testes das classes implementadas)
├── pom.xml
├── .gitignore                      
└── README.md
```

---
## 📦 Tecnologias / Ferramentas

Foi instalada a última versão do IntelliJ (disponível no [site da JetBrains](https://www.jetbrains.com/pt-br/idea/download/?section=windows)) e criado um novo projeto Java usando o Maven para esta atividade. 

---
## 🧱 Padrão Factory Method no Projeto

Principais classes:
 - **EventoFactory**: classe factory que tem como atributos classe e objeto, e instancia a classe requerida, que no caso será o tipo do evento, verifica se é da interface adequada, lança exceção caso não seja e retorna o objeto convertido para IEvento.
 - **IEvento**: interface na qual os tipos de Evento implementam, com os métodos agendar() e cancelar()
 - **Testes**: classes de teste para verificar se a Factory lança exceção caso o tipo do evento informado seja inválido, e se os outros tipos de evento executam os métodos de forma correta.

---
## 📄 Diagrama de classes
<img width="950" height="411" alt="image" src="https://github.com/user-attachments/assets/a9abdfca-e89a-4463-8ebc-6d1d04def772" />

