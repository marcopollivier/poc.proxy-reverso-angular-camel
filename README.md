# POC: Angular + Kong + Apache Camel

## Arquitetura
- **Frontend**: Angular (porta 4200)
- **Proxy**: Kong Gateway (porta 8000)
- **Backend**: Apache Camel + Spring Boot (porta 8080)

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
   - Frontend: http://localhost:4200
   - Kong Admin: http://localhost:8001
   - API via Kong: http://localhost:8000/api/hello

## Fluxo de dados
1. Frontend Angular faz requisição para Kong (porta 8000)
2. Kong roteia para o backend Camel (porta 8080)
3. Camel processa e retorna resposta JSON
4. Kong retorna resposta para o frontend

## Testando
- Acesse http://localhost:4200
- Clique no botão "Chamar API"
- Veja a resposta do backend Apache Camel
