# Tabela Periódica Mod - Minérios da Tabela Periódica

Um mod para Minecraft Java Edition (Fabric) que adiciona **todos os minérios da tabela periódica** ao jogo, com raridades baseadas na abundância real dos elementos na crosta terrestre.

## 🧪 Características

- **61 elementos metálicos** da tabela periódica
- **Raridades realistas** baseadas em dados geológicos reais
- **Sistema completo de itens**: minérios brutos, lingotes, pepitas e pós
- **Blocos de minério** em pedra normal e deepslate
- **Blocos de metal** para armazenamento
- **Geração de mundo** configurada por raridade

## 📊 Sistema de Raridade

Os minérios são classificados em 6 níveis de raridade baseados na abundância na crosta terrestre. A raridade define quantos veios aparecem, o tamanho deles, a faixa de altura e a chance de drop extra:

| Raridade | Abundância | Frequência | Tamanho do veio | Altura (Y) | Drop extra | Exemplos |
|---|---|---|---|---|---|---|
| COMMON | ≥ 1000 ppm | 3 por chunk | 8 | -64 a 128 | 5% | Alumínio, Titânio |
| UNCOMMON | ≥ 100 ppm | 2 por chunk | 6 | -64 a 96 | 10% | Manganês, Bário |
| RARE | ≥ 10 ppm | 1 por chunk | 5 | -64 a 64 | 15% | Níquel, Zinco |
| VERY_RARE | ≥ 1 ppm | 1 a cada 2 chunks | 4 | -64 a 32 | 25% | Estanho, Tungstênio |
| EPIC | ≥ 0.1 ppm | 1 a cada 4 chunks | 3 | -64 a 0 | 50% | Índio, Cádmio |
| LEGENDARY | < 0.1 ppm | 1 a cada 10 chunks | 3 | -64 a 16 | 100% | Platina, Prata, Ródio |

Os valores ficam no enum `OreRarity` em `ElementData.java`. Ferro, cobre e ouro não são adicionados, porque o jogo já tem esses minérios.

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

## 🧰 Scripts de texturas

Rode os scripts **a partir da raiz do projeto** (os caminhos são relativos a ela):

- `scripts/sync_textures.py`: copia as texturas feitas à mão de `textures_true/` para o mod. Roda sozinho em todo build.
- `scripts/generate_textures.py`: gera as texturas que faltam, tingindo o modelo `scripts/templates/raw_ore_clean.png` com a cor de cada elemento.
- `scripts/clean_template.py`: remove o fundo de `raw_ore.png` para criar o modelo limpo.
- `scripts/debug/`: scripts avulsos de análise e checagem de imagens.
