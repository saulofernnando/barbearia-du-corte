# 💈 Barbearia Du Corte

Sistema completo de agendamento online para a Barbearia Du Corte — Presidente Olegário/MG.

---

## 🗂️ Estrutura do Projeto

```
barbearia-du-corte/
├── frontend/
│   ├── index.html          # Página principal
│   ├── css/
│   │   └── style.css       # Estilos responsivos
│   └── js/
│       └── main.js         # Lógica do formulário e animações
│
└── backend/
    ├── pom.xml             # Dependências Maven
    └── src/
        └── main/
            ├── java/com/barbearia/
            │   ├── BarbeariaDuCorteApplication.java   # Classe principal
            │   ├── model/
            │   │   └── Agendamento.java               # Entidade JPA
            │   ├── repository/
            │   │   └── AgendamentoRepository.java     # Acesso ao banco
            │   ├── service/
            │   │   └── AgendamentoService.java        # Regras de negócio
            │   └── controller/
            │       └── AgendamentoController.java     # Endpoints REST
            └── resources/
                └── application.properties             # Configurações
```

---

## 🚀 Como rodar o projeto

### Pré-requisitos
- Java 17+
- Maven 3.8+

### Rodando o Backend

```bash
cd backend
mvn spring-boot:run
```

O servidor sobe em: `http://localhost:8080`

Console do banco H2: `http://localhost:8080/h2-console`

### Rodando o Frontend

Abra o arquivo `frontend/index.html` diretamente no navegador
ou use a extensão **Live Server** no VS Code.

---

## 📡 Endpoints da API

| Método | Endpoint | Descrição |
|--------|----------|-----------|
| GET    | `/api/agendamentos` | Lista todos os agendamentos |
| GET    | `/api/agendamentos/{id}` | Busca agendamento por ID |
| GET    | `/api/agendamentos/data?data=2025-06-10` | Busca por data |
| GET    | `/api/agendamentos/pendentes` | Lista pendentes |
| POST   | `/api/agendamentos` | Cria novo agendamento |
| PATCH  | `/api/agendamentos/{id}/status` | Atualiza status |
| DELETE | `/api/agendamentos/{id}` | Remove agendamento |

### Exemplo de requisição POST

```json
{
  "nome": "João Silva",
  "telefone": "34 99999-9999",
  "servico": "Corte de cabelo",
  "data": "2025-06-15",
  "horario": "10:00"
}
```

---

## 🛠️ Tecnologias

**Frontend**
- HTML5, CSS3, JavaScript puro
- Google Fonts (Poppins + Playfair Display)
- Font Awesome 6

**Backend**
- Java 17
- Spring Boot 3.2
- Spring Data JPA
- Banco H2 (memória)
- Lombok
- Maven

---

## 👨‍💻 Autor

Desenvolvido por **Saulo Fernando**
📍 Presidente Olegário – MG
📸 [@barbeariaducorte2025](https://instagram.com/barbeariaducorte2025)
