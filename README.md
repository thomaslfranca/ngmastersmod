# Tabela Periódica Mod - Minérios da Tabela Periódica

Um mod para Minecraft Java Edition (Fabric) que adiciona **todos os minérios da tabela periódica** ao jogo, com raridades baseadas na abundância real dos elementos na crosta terrestre.

## 🧪 Características

- **70+ elementos metálicos** da tabela periódica
- **Raridades realistas** baseadas em dados geológicos reais
- **Sistema completo de itens**: minérios brutos, lingotes, pepitas e pós
- **Blocos de minério** em pedra normal e deepslate
- **Blocos de metal** para armazenamento
- **Geração de mundo** configurada por raridade

## 📊 Sistema de Raridade

Os minérios são classificados em 6 níveis de raridade baseados na abundância na crosta terrestre:

- **COMMON** (Comum): Abundância ≥ 1000 ppm (ex: Ferro, Alumínio)
- **UNCOMMON** (Incomum): Abundância ≥ 100 ppm (ex: Titânio, Manganês)
- **RARE** (Raro): Abundância ≥ 10 ppm (ex: Cobre, Zinco)
- **VERY_RARE** (Muito Raro): Abundância ≥ 1 ppm (ex: Prata, Ouro)
- **EPIC** (Épico): Abundância ≥ 0.1 ppm (ex: Platina, Paládio)
- **LEGENDARY** (Lendário): Abundância < 0.1 ppm (ex: Ródio, Ítrio)

## 🛠️ Requisitos

- **Java 17** ou superior
- **Minecraft 1.20.1**
- **Fabric Loader 0.14.22+**
- **Fabric API 0.88.1+**

## 📦 Como compilar

### Linux/Mac
```bash
cd mod
chmod +x gradlew
./gradlew build
```

### Windows
```bash
cd mod
gradlew.bat build
```

O arquivo `.jar` do mod será gerado em `build/libs/`.

## 🎮 Como executar para desenvolvimento

### Linux/Mac
```bash
./gradlew runClient
```

### Windows
```bash
gradlew.bat runClient
```

## 📁 Estrutura do Projeto

```
mod/
├── src/main/java/com/ngmasters/ngmastersmod/
│   ├── element/              # Sistema de elementos da tabela periódica
│   │   ├── ElementData.java  # Dados de elementos (raridade, abundância)
│   │   └── PeriodicTable.java # Registro de todos os elementos
│   ├── item/                 # Itens do mod
│   │   └── ModItems.java     # Registro de itens (lingotes, pepitas, etc.)
│   ├── block/                 # Blocos do mod
│   │   └── ModBlocks.java    # Registro de blocos (minérios, metais)
│   ├── world/gen/            # Geração de mundo
│   │   └── ModWorldGen.java  # Configuração de geração de minérios
│   ├── NgMastersMod.java     # Classe principal
│   └── NgMastersModClient.java # Cliente
└── src/main/resources/       # Recursos (texturas, modelos, traduções)
```

## 🎨 Texturas

As texturas dos minérios devem ser criadas manualmente. Cada elemento precisa de:

- Textura do minério (`textures/block/{element}_ore.png`)
- Textura do minério em deepslate (`textures/block/deepslate_{element}_ore.png`)
- Textura do bloco de minério bruto (`textures/block/raw_{element}_block.png`)
- Textura do bloco de metal (`textures/block/{element}_block.png`)
- Textura do item de minério bruto (`textures/item/raw_{element}.png`)
- Textura do lingote (`textures/item/{element}_ingot.png`)
- Textura da pepita (`textures/item/{element}_nugget.png`)
- Textura do pó (`textures/item/{element}_dust.png`)

## 🔧 Adicionando Novos Elementos

Para adicionar um novo elemento, edite `PeriodicTable.java`:

```java
registerElement("Nome", "Símbolo", número_atômico, abundância_ppm, true);
```

O sistema automaticamente criará todos os itens e blocos necessários.

## 📝 Licença

MIT

## 🙏 Créditos

- Dados de abundância baseados em dados geológicos da crosta terrestre
- Mod desenvolvido para Minecraft Java Edition com Fabric
