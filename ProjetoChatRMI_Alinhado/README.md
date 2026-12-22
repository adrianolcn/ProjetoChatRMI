# Projeto Chat RMI - Sistemas Distribuidos

Projeto academico simples em Java RMI, alinhado ao esqueleto fornecido em aula.

## Requisitos

- JDK 17 ou superior
- Linux, macOS ou Windows com Java configurado

## Porta

O RMI Registry utiliza a porta **1094**.

## Estrutura

- `ChatServerInterface`: contrato remoto do servidor
- `ChatServerImpl`: implementacao do servidor
- `Main`: inicializacao do servidor e do RMI Registry
- `ChatClientInterface`: callback remoto do cliente
- `ChatClientImpl`: implementacao do callback
- `ClientMain`: programa interativo do cliente

## Executar

```bash
chmod +x compile.sh run-server.sh run-client.sh
./compile.sh
```

Terminal 1:

```bash
./run-server.sh
```

Terminal 2:

```bash
./run-client.sh
```

Terminal 3:

```bash
./run-client.sh
```

Use `/usuarios` para listar os participantes e `/sair` para desconectar um cliente.
