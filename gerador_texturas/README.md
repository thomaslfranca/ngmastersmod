# Gerador de Texturas 16×16

Ferramenta separada do mod (não entra no build nem no jar).

**Online:** https://thomaslfranca.github.io/ngmastersmod/gerador_texturas/ (sem gravar arquivos).

**Para usar, veja [COMO_USAR.md](COMO_USAR.md)** (passo a passo simples). Atalho:

```bash
./abrir.sh                 # liga o servidor e abre http://localhost:8765/criar.html
```

## criar.html: texturas novas de brutos

Duas referências, como no trabalho à mão:

1. **Fotos reais do elemento bruto (principal).** Arrastadas, coladas, por link, ou buscadas
   (foto do artigo da Wikipédia + Wikimedia Commons, via `servidor.py`). De cada foto:
   - recorta a pedra do fundo (cores da moldura da foto = fundo; limiar de Otsu; maior pedaço);
   - guarda o **contorno** (raio em 72 direções), simplificado em lados retos (Douglas-Peucker);
   - guarda uma grade 48×48 com a **claridade** e onde há **mancha** (pixels com matiz bem
     diferente da cor dominante, ex.: malaquita no cobre);
   - tira a **cor principal** (média dos pixels da cor dominante) e a **cor da mancha**.
2. **Suas texturas feitas à mão (estilo).** Para cada pixel, olha a situação (lados que são
   borda, distância às bordas de cima/esquerda e de baixo/direita, tons de cima e da esquerda)
   e sorteia um tom entre os que você usou nessa situação.

Na geração, a forma é o contorno de uma foto (girado, espelhado, esticado um pouco); a luz da
foto é casada com a distribuição de tons que você usa no miolo das peças e puxa o sorteio
("seguir a foto"); o contorno continua seguindo o estilo. Mancha onde a foto tem mancha. Cores:
rampa de 7 tons a partir das cores da foto. Sem foto, as formas são inventadas como antes.
Por enquanto só faz **brutos**; lingotes e minérios ainda não.

## gerador.html: recolorir um molde

Pega uma textura feita à mão e troca só as cores, mantendo o desenho e o sombreamento.

## Como funciona

1. `extrair.py` lê as texturas feitas à mão (`../textures_true/raw`, `ingot`, `ore` e a
   pasta `fontes_extra/`) e transforma cada uma num **molde**:
   - as cores da textura, ordenadas do escuro para o claro;
   - os **materiais**: grupos de cores que formam uma parte (ex.: no manganês, o vermelho e
     o azul; no minério, a pedra e o mineral; no bário, o corpo e a mancha).
2. `gerador.html` recolore cada material: você escolhe uma cor base e cada pixel mantém a
   mesma diferença de claridade, saturação e matiz que tinha no desenho original. Sem
   mexer em nada, o resultado é idêntico ao original.

## Uso

```bash
python3 extrair.py         # (re)gera moldes.js; o servidor.py também roda isso ao guardar
python3 servidor.py        # e abra http://localhost:8765/gerador.html
```

Na página:
- escolha o tipo (brutos, lingotes, minérios) e um molde;
- escolha o **elemento**: o nome do arquivo já sai no padrão de `textures_true/`
  (ex.: `raw_nickel.png`, `nickel_ingot.png`, `nickel_ore.png`), e o material principal
  recebe o matiz do elemento (suavizado);
- ajuste cada material (cor, claridade, contraste, saturação) ou clique numa **sugestão**;
- "sombra fria / brilho quente" puxa as sombras para o azul e os brilhos para o amarelo;
- **Baixar PNG**. Para usar no mod, coloque o PNG em `../textures_true/<pasta>/` e rode o build.

Para retocar no GIMP: `./paraxcf.sh pasta_com_os_png` cria um `.xcf` ao lado de cada PNG.

## Adicionando moldes

Toda textura nova que você desenhar à mão e colocar em `textures_true/` vira molde quando
rodar `extrair.py` de novo. Texturas aprovadas que estão fora de lá vão em `fontes_extra/`
(o nome do arquivo diz o tipo: `..._ingot`, `..._ore`, senão é bruto).

Moldes extras de agora: `barium_ingot.png` (lingote de bário aprovado) e
`raw_lead_galena.png` (galena aprovada).
