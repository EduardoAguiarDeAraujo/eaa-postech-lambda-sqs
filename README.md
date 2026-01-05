# Prática de Aula Quarkus e AWS Lambda

## Preparando o ambiente

### Instalando o AWS CLI no WSL:
```bash
sudo apt update
sudo apt install -y unzip curl
curl "https://awscli.amazonaws.com/awscli-exe-linux-x86_64.zip" -o "awscliv2.zip"
unzip awscliv2.zip
sudo ./aws/install
sudo apt update
sudo apt install openjdk-17-jdk  # Or openjdk-21-jdk for newer
aws configure
```
- Quando executar o comendo "aws configure" será solicitado as seguintes informações:
  - Access key ID: ACCESS_KEY_ID
  - Secret access key: SECRET_ACCESS_KEY
  - region: us-east-1
  - format: json
### Criar role no AWS-IAM; 
- Service: Lambda
- Name: QuarkusDemoLambdaRole
  - AmazonSQSFullAcess
  - AmazonLambdaBasicExecutionRole

- Copiar ARN:
```text
arn:aws:iam::AWS_ACCOUNT_ID:role/QuarkusDemoLambdaRole
```
### Criação do AWS Lambda
1. Executar os comando:
```bash
export LAMBDA_ROLE_ARN="arn:aws:iam::AWS_ACCOUNT_ID:role/QuarkusDemoLambdaRole"
```
2. Adicionar a variavel abaixo no application.properties:
```text
quarkus.lambda.handler=paymentprocess
```
3. Executar os comandos:
```text
./mvnw package -Dquarkus.lambda.handler=paymentprocess
```
4. Renomear o arquivo target/function.zip para target/payment-process-function.zip

5. Abrir o arquivo manage.sh e alterar o trecho de código conforme abaixo:
```text
FUNCTION_NAME=PaymentProcess
HANDLER=io.quarkus.amazon.lambda.runtime.QuarkusStreamHandler::handleRequest
RUNTIME=java${JAVA_MAJOR_VERSION_NUM}
ZIP_FILE=fileb:///mnt/c/Workspace/FIAP/Fase-4/lambda-usando-filas/target/payment-process-function.zip
```
6. Executar o comando abaixo para criar a função lambda no AWS
```bash
bash target/manage.sh create
```

- Repetir os passos de 2 a 6 para criar a função PaymentReader



