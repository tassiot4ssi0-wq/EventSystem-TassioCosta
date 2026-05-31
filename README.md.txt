# 🎯 Sistema de Eventos da Cidade

Sistema em Java para cadastro e gerenciamento de eventos, desenvolvido como atividade acadêmica.

## ✨ Funcionalidades

- ✅ Cadastro de usuários (nome, email, telefone, data nascimento)
- ✅ Cadastro de eventos com nome, endereço, categoria, horário e descrição
- ✅ 6 categorias de eventos (Festas, Esportes, Shows, Conferências, Workshops, Outros)
- ✅ Participação e cancelamento em eventos
- ✅ Ordenação por horário e verificação de eventos atuais
- ✅ Listagem de eventos já ocorridos
- ✅ Persistência em arquivo (events.data)
- ✅ Interface em console

## 🛠️ Tecnologias

- Java 17+
- Paradigma Orientado a Objetos
- Arquitetura em camadas (Model-Service-Repository)
- Persistência em arquivo .data

## 📁 Estrutura do Projeto

EventSystem/
├── src/
│ ├── Main.java
│ ├── model/
│ │ ├── User.java
│ │ ├── Event.java
│ │ └── EventCategory.java
│ ├── service/
│ │ ├── EventService.java
│ │ └── UserService.java
│ └── repository/
│ └── EventRepository.java
└── events.data


## 🚀 Como Executar

1. Clone o repositório
2. Abra o projeto em sua IDE favorita (IntelliJ, Eclipse, NetBeans)
3. Execute a classe `Main.java`
4. Cadastre-se e comece a gerenciar eventos!

## 📝 Exemplo de Uso


============================================================
🎯 SISTEMA DE EVENTOS DA CIDADE
============================================================

Deseja se cadastrar? (S/N): S

📝 CADASTRO DE USUÁRIO
Nome completo: João Silva
Email: joao@email.com
Telefone: (11) 99999-9999

✅ Usuário cadastrado com sucesso!


## 👥 Autor

[Seu Nome] - Desenvolvimento completo

## 📄 Licença

Este projeto é para fins educacionais.