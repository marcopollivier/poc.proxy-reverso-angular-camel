# POC: Angular + Kong + Apache Camel

## Arquitetura
- **Frontend**: Angular (porta 3000)
- **Proxy**: Kong Gateway (porta 9000)
- **Backend**: Apache Camel + Spring Boot (porta 9080)

## Como executar

1. Instalar dependências:
   ```bash
   # Instalar Maven (se não tiver)
   brew install maven
   
   # Instalar Docker (se não tiver)
   brew install docker
   ```

2. Executar a POC:
   ```bash
   ./build.sh
   ```

3. Acessar:
   - Frontend: http://localhost:3000
   - Kong Admin: http://localhost:9001
   - API via Kong: http://localhost:9000/api/hello
   - Backend direto: http://localhost:9080/api/hello

## Fluxo de dados
1. Frontend Angular faz requisição para Kong (porta 9000)
2. Kong roteia para o backend Camel (porta 9080)
3. Camel processa e retorna resposta JSON
4. Kong retorna resposta para o frontend

## Testando
- Acesse http://localhost:3000
- Clique no botão "Chamar API"
- Veja a resposta do backend Apache Camel

## Status da aplicação
✅ **Aplicação rodando com sucesso!**

Todos os serviços estão funcionando:
- Frontend Angular: http://localhost:3000
- Kong Gateway: http://localhost:9000
- Backend Apache Camel: http://localhost:9080
