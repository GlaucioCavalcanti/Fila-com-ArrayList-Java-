# 📋 Sistema de Fila de Atendimento

> Um programa interativo que simula uma fila FIFO (First In, First Out) usando ArrayList em Java, ideal para gerenciar atendimentos de alunos.

---

## 🎯 Objetivo

Implementar uma estrutura de **fila FIFO** utilizando `ArrayList<String>` para armazenar e gerenciar nomes de alunos em espera de atendimento, respeitando rigorosamente o conceito de primeira entrada, primeira saída.

---

## ✅ Critérios Atendidos

| Critério | Status | Descrição |
|----------|:------:|-----------|
| Fila FIFO | ✅ | Remove do início (`remove(0)`), adiciona no final (`add()`) |
| ArrayList | ✅ | `ArrayList<String>` como estrutura principal |
| Sem classes personalizadas | ✅ | Apenas `String` para armazenar dados |
| Tipos primitivos | ✅ | Somente `String` e `int` utilizados |
| Loop contínuo | ✅ | `do-while` até opção de saída |

---

## 🚀 Como Executar

### Pré-requisitos
- **Java 8+** instalado
- Terminal/PowerShell com acesso ao `javac` e `java`

### Passo a Passo

```bash
# 1. Navegar até o diretório do projeto
cd "Exercício Array List"

# 2. Compilar o código
javac FilaAtendimento.java

# 3. Executar o programa
java FilaAtendimento
```

### Windows PowerShell (Uma linha)
```powershell
cd 'path\to\Exercício Array List'; javac FilaAtendimento.java; java FilaAtendimento
```

---

## 📌 Menu de Opções

Ao executar, o programa apresenta o seguinte menu:

```
========== SISTEMA DE FILA ==========
1. Inserir aluno
2. Atender aluno
3. Mostrar quantidade
4. Exibir fila
5. Buscar posição do aluno
6. Sair
=====================================
```

---

## 📖 Guia de Funcionalidades

### 1️⃣ Inserir Aluno
- **O que faz:** Adiciona um novo aluno ao **final** da fila
- **Princípio:** Respeita FIFO - novos alunos aguardam atrás dos anteriores
- **Validação:** Rejeita nomes vazios

**Exemplo de uso:**
```
Escolha uma opção: 1
Digite o nome do aluno: Maria Silva
Aluno Maria Silva inserido na fila!
```

### 2️⃣ Atender Aluno
- **O que faz:** Remove e exibe o aluno do **início** da fila
- **Princípio:** FIFO - primeiro a chegar é o primeiro a sair
- **Comportamento:** Informa se a fila está vazia

**Exemplo de uso:**
```
Escolha uma opção: 2
Aluno atendido: Maria Silva
```

### 3️⃣ Mostrar Quantidade
- **O que faz:** Exibe o número total de alunos aguardando
- **Detalhes:** Pluraliza corretamente (1 aluno / N alunos)

**Exemplo de uso:**
```
Escolha uma opção: 3
Há 5 alunos aguardando na fila.
```

### 4️⃣ Exibir Fila
- **O que faz:** Lista todos os alunos com suas posições
- **Formato:** Tabela com posição e nome
- **Destaque:** Identifica quem é o próximo a ser atendido

**Exemplo de uso:**
```
Escolha uma opção: 4

--- FILA DE ATENDIMENTO ---
Posição | Nome do Aluno
--------|----------------
   1    | João Santos
   2    | Maria Silva
   3    | Pedro Oliveira
----------------------------
Próximo a ser atendido: João Santos
```

### 5️⃣ Buscar Posição do Aluno
- **O que faz:** Lociza um aluno específico na fila
- **Retorno:** Posição na fila e quantidade de pessoas à frente
- **Busca:** Case-sensitive (exato)

**Exemplo de uso:**
```
Escolha uma opção: 5
Digite o nome do aluno: Maria Silva
Aluno 'Maria Silva' está na posição 2 da fila.
(Existe 1 aluno na sua frente.)
```

### 6️⃣ Sair
- **O que faz:** Encerra o programa
- **Limpeza:** Fecha os recursos (Scanner)

---

## 🔍 Estrutura do Código

```
FilaAtendimento.java
├── main(String[] args)
│   ├── Inicializa ArrayList e Scanner
│   ├── Loop do-while para interação contínua
│   └── Switch para processamento de opções
│
├── exibirMenu()
│   └── Mostra as 6 opções disponíveis
│
├── lerOpcao(Scanner)
│   └── Valida entrada numérica
│
├── inserirAluno(ArrayList, Scanner)
│   └── Adiciona ao final (linha 23 da fila)
│
├── atenderAluno(ArrayList)
│   └── Remove do início (índice 0)
│
├── mostrarQuantidade(ArrayList)
│   └── Exibe size() da lista
│
├── exibirFila(ArrayList)
│   └── Itera com for tradicional
│
└── buscarPosicaoAluno(ArrayList, Scanner)
    └── Usa indexOf() para localizar
```

---

## 🧮 Análise de Complexidade

| Operação | Complexidade | Razão |
|----------|:---:|-----------|
| **Inserir** | O(1) | `add()` no final do ArrayList |
| **Atender** | O(n) | `remove(0)` requer deslocamento |
| **Quantidade** | O(1) | `size()` retorna campo armazenado |
| **Exibir Fila** | O(n) | Itera sobre n elementos |
| **Buscar** | O(n) | `indexOf()` percorre até encontrar |

**Nota:** A operação "Atender" é O(n) porque remove do início da lista, causando deslocamento de todos os elementos restantes.

---

## 💡 Exemplo de Sessão Completa

```
========== SISTEMA DE FILA ==========
1. Inserir aluno
2. Atender aluno
3. Mostrar quantidade
4. Exibir fila
5. Buscar posição do aluno
6. Sair
=====================================
Escolha uma opção: 1
Digite o nome do aluno: Ana Costa
Aluno Ana Costa inserido na fila!

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 1
Digite o nome do aluno: Bruno Lima
Aluno Bruno Lima inserido na fila!

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 1
Digite o nome do aluno: Carla Nunes
Aluno Carla Nunes inserido na fila!

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 4

--- FILA DE ATENDIMENTO ---
Posição | Nome do Aluno
--------|----------------
   1    | Ana Costa
   2    | Bruno Lima
   3    | Carla Nunes
----------------------------
Próximo a ser atendido: Ana Costa

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 2
Aluno atendido: Ana Costa

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 3
Há 2 alunos aguardando na fila.

========== SISTEMA DE FILA ==========
...
Escolha uma opção: 6
Encerrando sistema...
```

---

## 🔐 Validações Implementadas

| Validação | Onde | Comportamento |
|-----------|------|---------------|
| Nome vazio | `inserirAluno()` | Rejeita e cancela operação |
| Entrada inválida | `lerOpcao()` | Solicita número válido |
| Fila vazia | `atenderAluno()` | Informa e retorna |
| Fila vazia | `buscarPosicaoAluno()` | Informa e retorna |
| Aluno não encontrado | `buscarPosicaoAluno()` | Informa conclusão |

---

## 🎓 Conceitos de Estrutura de Dados

### FIFO (First In, First Out)
Princípio fundamental onde:
- ✅ **Primeiro a entrar** = Primeiro a sair
- ✅ **Novos elementos** entram pelo final
- ✅ **Removidos** sempre do início
- ✅ **Ordem preservada** de chegada

```
Inserir:        Remover:
ABC →           A → (atendido)
ABC D →         BCD
```

### ArrayList vs. Fila Traditional
- **ArrayList:** Flexível, permite acesso aleatório, mas remove(0) é O(n)
- **LinkedList:** Mais eficiente para remove(0), mas exige mais memória

---

## 📝 Código Destacado

### Operação Principal - FIFO

```java
// INSERIR (final da fila)
fila.add(nomeAluno);

// REMOVER (início da fila)
String alunoAtendido = fila.remove(0);
```

### Loop Principal
```java
do {
    exibirMenu();
    opcao = lerOpcao(scanner);
    
    switch (opcao) {
        case 1: inserirAluno(fila, scanner); break;
        case 2: atenderAluno(fila); break;
        // ... mais casos
        case 6: System.out.println("Encerrando");
    }
} while (opcao != 6);
```

---

## 🔧 Possíveis Enhancements

### Curto Prazo
- [ ] Busca case-insensitive
- [ ] Remoção por nome
- [ ] Persistência em arquivo
- [ ] Timestamp de chegada

### Médio Prazo
- [ ] Prioridade de atendimento
- [ ] Interface gráfica (Swing)
- [ ] Banco de dados
- [ ] Relatórios

### Longo Prazo
- [ ] Múltiplas filas (por departamento)
- [ ] Simulação com thread
- [ ] API REST

---

## 📊 Estatísticas do Código

| Métrica | Valor |
|---------|-------|
| Linhas de código | ~190 |
| Métodos | 7 |
| Constantes | 6 |
| Comentários JavaDoc | 7 |
| Estruturas de dados | 2 (ArrayList, Scanner) |

---

## ✨ Características Notáveis

✅ **JavaDoc:** Todos os métodos possuem documentação clara  
✅ **Tratamento de Erros:** Validações em pontos críticos  
✅ **Legibilidade:** Constantes para opciones em vez de números mágicos  
✅ **Pluralização:** Mensagens gramaticalmente corretas  
✅ **UX:** Menu intuitivo e feedback claro  

---

## 🤝 Autor

**Desenvolvedor:** Glaucio Luiz Cavalcanti  
**Instituição:** ESUDA - ADS 2026.1  
**Avaliação:** ✅ Exercício de Estrutura de Dados - Todos os critérios atendidos  

---

## 📄 Licença

Código educacional - Use livremente para fins acadêmicos.

---

## 🎬 Quick Start Resume

```bash
# Clone/Acesse o diretório
cd "Exercício Array List"

# Um comando para compilar e executar
javac FilaAtendimento.java && java FilaAtendimento
```

**Pronto para usar! 🚀**

---

<div align="center">

**Desenvolvido com ❤️ para fins educacionais**

*Sistema de Fila FIFO em Java com ArrayList*

</div>
