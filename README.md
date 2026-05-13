# Parking_app

## 1. Objetivo Central

O **Parking_app** é uma solução multiplataforma para a gestão operacional de estacionamentos particulares.  
O sistema foca no controle preciso de fluxo de veículos (entrada e saída), cálculo automatizado de tarifas com base no tempo de permanência e suporte à gestão multi-unidade (*multitenancy*).

---

## 2. Funcionalidades Principais (MVP)

### Registro de Fluxo
- Entrada e saída de veículos
- Captura de:
  - Placa
  - Modelo
  - Cor
  - Timestamp da operação

### Motor de Tarifação
Cálculo automático de valores considerando:
- Período de carência (tolerância)
- Valor da hora inicial
- Horas adicionais
- Tabelas de preços diferenciadas
  - Exemplo:
    - Avulso
    - Mensalista

### Gestão de Pátio
- Visualização em tempo real dos veículos estacionados
- Controle de ocupação das vagas

### Histórico e Financeiro
- Relatório de fechamento de caixa
- Histórico de tickets finalizados

### Isolamento de Dados
- Suporte para múltiplas unidades operacionais
- Estrutura multitenancy

---

## 3. Especificações Técnicas

### Backend
- Java 21
- Spring Boot 3

### Mobile
- Flutter

### Persistência
- PostgreSQL
  - Dados relacionais
  - Dados transacionais

### Arquitetura e Qualidade
- TDD (*Test-Driven Development*)
- Arquitetura em camadas:
  - Controller
  - Service
  - Repository

### Infraestrutura de Desenvolvimento
Ambiente otimizado para baixo consumo de hardware:
- VS Code
- PostgreSQL nativo
- Sem Docker Desktop

---

## 4. Diferenciais Operacionais

### Resiliência Térmica
O ambiente de desenvolvimento foi pensado para funcionar de forma eficiente em máquinas com restrições de aquecimento e consumo de recursos.

### Offline First (Roadmap)
Capacidade futura de registrar entradas e operações no aplicativo Flutter mesmo com instabilidade ou ausência de conexão com a internet.

---

## Roadmap Futuro

- Integração com leitores OCR de placas
- Dashboard administrativo
- Sistema de mensalistas
- Controle de permissões e usuários
- Relatórios avançados
- Sincronização offline
- Notificações em tempo real
- Integração com gateways de pagamento

---

## Licença

Projeto em desenvolvimento para fins de estudo, arquitetura de software e evolução prática de engenharia backend/mobile.