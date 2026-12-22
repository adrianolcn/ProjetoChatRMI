# Chat com Java RMI

Chat de terminal em que vários clientes conversam em uma mesma sala por meio de **Java RMI**. Projeto acadêmico da disciplina de Sistemas Distribuídos (UCSal).

## Como funciona

1. O servidor cria o RMI Registry na porta `1094` e publica o serviço `ChatServer`.
2. Cada cliente localiza o serviço e se registra com um nome único, enviando uma referência remota de si mesmo.
3. Ao receber uma mensagem, o servidor a entrega a todos os participantes por **callback remoto**.
4. Clientes que não respondem são removidos da sala.

## Executar

Requer JDK 17 ou superior.

```bash
cd ProjetoChatRMI_Alinhado
chmod +x compile.sh run-server.sh run-client.sh
./compile.sh
./run-server.sh   # terminal 1
./run-client.sh   # terminais 2, 3, ...
```

Comandos dentro do chat:

- `/usuarios`: lista quem está na sala
- `/sair`: deixa a sala

## Mais detalhes

- [README do código](ProjetoChatRMI_Alinhado/README.md), com o papel de cada classe
- [Guia didático (.docx)](Guia_Didatico_Chat_RMI.docx)
