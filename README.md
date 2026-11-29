# apiHandzy

API REST desenvolvida em Java com Spring Boot, Spring Data JPA e banco relacional H2, seguindo a arquitetura MVC, para o controle de clientes, produtos/serviços e pedidos da agência **Handzy**.

## Tecnologias
- Java 8
- Spring Boot 2.7.18
- Spring Data JPA
- Banco de dados H2 (em memória)
- Maven Wrapper (`mvnw` / `mvnw.cmd`)

## Estrutura MVC
- `br.com.handzy.api.model`: entidades `Cliente`, `Produto` e `Pedido`
- `br.com.handzy.api.repository`: interfaces JPA `ClienteRepository`, `ProdutoRepository` e `PedidoRepository`
- `br.com.handzy.api.controller`: controllers REST `ClienteController`, `ProdutoController` e `PedidoController`

## Como executar
No diretório `apiHandzy`:

```bash
./mvnw.cmd spring-boot:run
```

A aplicação sobe em `http://localhost:8080`.
O console do banco H2 fica disponível em `http://localhost:8080/h2-console` (JDBC URL: `jdbc:h2:mem:handzydb`, usuário `sa`, senha em branco).

## Endpoints

### Clientes (`/clientes`)
- `POST /clientes` — cadastrar cliente
- `GET /clientes` — listar todos os clientes
- `GET /clientes/{id}` — consultar cliente por ID
- `PUT /clientes/{id}` — atualizar cliente
- `DELETE /clientes/{id}` — remover cliente

### Produtos (`/produtos`)
- `POST /produtos` — cadastrar produto/serviço
- `GET /produtos` — listar todos os produtos
- `GET /produtos/{id}` — consultar produto por ID
- `PUT /produtos/{id}` — atualizar produto
- `DELETE /produtos/{id}` — remover produto

### Pedidos (`/pedidos`)
- `POST /pedidos` — registrar pedido
- `GET /pedidos` — listar todos os pedidos
- `GET /pedidos/{id}` — consultar pedido por ID
- `PUT /pedidos/{id}` — atualizar pedido
- `DELETE /pedidos/{id}` — remover pedido
