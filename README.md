# 🚗 Cadastro de Carros — Exercício de Orientação a Objetos em Java

Projeto desenvolvido como exercício prático de **Orientação a Objetos (POO)** em Java, explorando criação de classes, objetos, atributos, construtores e vetores.

---

## 📋 Descrição

O programa permite que o usuário cadastre até **50 carros**, informando os dados de cada um. Ao final, exibe a lista completa com o nome de todos os carros, a quantidade total cadastrada e a soma dos preços.

---

## 🎯 Objetivos do Exercício

- [x] Permitir que o usuário defina quantos carros deseja cadastrar (máximo 50)
- [x] Criar objetos do tipo `Carro` com atributos definidos pelo usuário
- [x] Armazenar os objetos em um **vetor de tipo Carro**
- [x] Exibir o nome de todos os carros, a quantidade total e a soma dos preços

---

## 🗂️ Estrutura do Projeto

```
📁 projeto-carros
├── Carro.java   → Classe modelo com atributos e construtor
└── Main.java    → Classe principal com lógica do programa
```

---

## 🧱 Classe `Carro`

| Atributo | Tipo     | Descrição              |
|----------|----------|------------------------|
| nome     | `String` | Nome do carro          |
| marca    | `String` | Marca do fabricante    |
| ano      | `int`    | Ano de fabricação      |
| preco    | `double` | Preço do veículo (R$)  |

---

## ▶️ Como Executar

### Pré-requisitos
- Java JDK 8 ou superior instalado
- Terminal / IDE de sua preferência (IntelliJ, Eclipse, VS Code)

### Passos

```bash
# 1. Clone o repositório
git clone https://github.com/seu-usuario/cadastro-carros.git

# 2. Acesse a pasta do projeto
cd cadastro-carros

# 3. Compile os arquivos
javac Carro.java Main.java

# 4. Execute o programa
java Main
```

---

## 💻 Exemplo de Uso

```
Quantos carros deseja cadastrar? (máximo 50): 2

--- Cadastro do Carro 1 ---
Nome do carro: Civic
Marca: Honda
Ano: 2022
Preço (R$): 120000

--- Cadastro do Carro 2 ---
Nome do carro: Onix
Marca: Chevrolet
Ano: 2023
Preço (R$): 85000

========================================
         LISTA DE CARROS CADASTRADOS    
========================================
1. Civic | Honda | Ano: 2022 | R$ 120000,00
2. Onix  | Chevrolet | Ano: 2023 | R$ 85000,00
----------------------------------------
Total de carros cadastrados : 2
Soma total dos preços       : R$ 205.000,00
========================================
```

---

## 📚 Conceitos Aplicados

- **Classe e Objeto** — criação da classe `Carro` e instanciação de múltiplos objetos
- **Atributos** — armazenamento de dados em cada objeto
- **Construtor** — inicialização dos atributos na criação do objeto
- **Vetor de Objetos** — armazenamento de múltiplos objetos em um array
- **Entrada de Dados** — uso da classe `Scanner` para leitura do console
- **Laços de Repetição** — uso de `for` e `do-while` para controle de fluxo

---

## 👨‍💻 Autor

Desenvolvido como parte dos estudos de **Orientação a Objetos em Java**.