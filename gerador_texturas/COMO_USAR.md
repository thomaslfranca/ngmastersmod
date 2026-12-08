# Como usar o gerador de texturas

## Abrir

**Online (de qualquer computador):** https://thomaslfranca.github.io/ngmastersmod/gerador_texturas/

Ali tudo funciona, menos gravar arquivos: "guardar como exemplo" e "Salvar no arquivo" não aparecem
(use **Baixar PNG**). As suas texturas que aparecem online são as do último push.

**No seu computador (com salvar direto nos arquivos):**

No terminal, na pasta do mod:

```bash
./gerador_texturas/abrir.sh
```

O navegador abre sozinho em **http://localhost:8765/criar.html**.
Se não abrir, digite esse endereço no navegador.

> Não abra o arquivo `criar.html` com dois cliques: assim as suas texturas não carregam.
> Sempre pelo endereço `localhost:8765`.

Para desligar: `Ctrl+C` no terminal onde o servidor está rodando.

## Criar uma textura (passo a passo)

A página tem 3 partes, numeradas.

### 1. Fotos do elemento (a referência principal)

1. Escolha o **elemento** na lista (ex.: Copper). Isso já preenche a busca e o nome do arquivo.
2. Coloque fotos reais do elemento bruto, de um destes jeitos:
   - clique em **buscar**: aparecem fotos livres. A primeira é a foto do artigo da Wikipédia.
     **Clique nas fotos boas** para usar;
   - **arraste** uma foto do Google Imagens (de outra aba) ou de uma pasta para a caixa
     tracejada;
   - copie uma imagem e cole com **Ctrl+V** na página;
   - cole o **link** de uma imagem e clique em **usar**.
3. Cada foto usada aparece numa lista com duas imagens: a foto e **o que foi recortado como
   pedra**. Se o recorte ficou errado (pegou o fundo, ou é um desenho/diagrama), clique no
   **×** para tirar a foto. Clicar na foto desliga ou religa sem tirar.

Dicas para escolher fotos:
- uma pedra só, num fundo liso (branco, preto ou cinza), funciona melhor;
- 2 a 4 fotos dão mais variedade;
- da foto saem a **forma**, a **cor** e as **manchas** (ex.: o verde da oxidação no cobre).

### 2. Estilo: aprender com

São as suas texturas feitas à mão. O gerador copia delas o **jeito de luz e sombra**: contorno
claro em cima/esquerda, escuro embaixo/direita, divisões entre pedaços etc.
As de **borda verde** estão em uso (já começam todas marcadas). Clique numa para tirar ou pôr.

**Sem nenhuma foto**, a forma e a luz vêm dessas texturas marcadas: cada opção pega o contorno e
o jeito de luz de uma delas (girado, espelhado, esticado um pouco). Marque só as parecidas com o
que você quer: por exemplo, só o magnésio dá pedras em blocos com divisões; só o potássio dá
pedras redondas. Para formas sorteadas, troque **sem foto, forma de** para "inventada" (coluna
da direita, em Forma).

**Editar as suas texturas:** passe o mouse numa delas e clique no **✎** do canto. Ela abre no
editor de pixels. **Salvar no arquivo** grava por cima do arquivo original (ex.:
`textures_true/raw/raw_barium.png`). Antes de gravar, uma cópia da versão antiga vai para
`gerador_texturas/backup/`. Depois de salvar, a lista de texturas se atualiza sozinha.

### 3. Gerar e escolher

1. Clique em **Gerar novas**: aparecem 16 opções.
2. Clique numa para ver grande e no inventário.
3. Ajustes:
   - **mesma forma, outro sombreado** / **mesma forma, outra cor**;
   - na coluna da direita:

     | Controle | O que faz |
     |---|---|
     | **seguir a foto** | quanto a luz e as manchas seguem a foto (0 = só o seu estilo) |
     | **lados retos** | quanto o contorno da foto vira uma forma de lados retos |
     | **girar** | quanto as variações podem girar a forma |
     | **cor principal** | a cor da pedra. Ao pôr uma foto, vira a cor média das fotos; depois, mudar aqui recolore **todas** as opções na hora |
     | **variar a cor** | quanto cada opção pode fugir um pouco da cor escolhida (0 = todas iguais) |
     | **tons da cor** | quantas cores diferentes o miolo da pedra usa, sem contar a borda (2 a 6; 6 = todas). Muda na hora |
     | **mais escuro / mais claro** | negativo = mais pixels escuros, positivo = mais pixels claros, 0 = como nas suas texturas |
     | **contraste** | distância entre o tom mais claro e o mais escuro |

   - **Peças**: cada linha é um pedaço da pedra. A 1ª é a principal; as outras ficam na frente
     dela, metade para fora da borda.
     - **pixels**: tamanho do pedaço (as suas texturas têm de 120 a 165 pixels no total). Parte
       da peça principal fica escondida atrás das outras. Se tudo junto não couber em 16×16,
       encolhe tudo junto.
     - **borda**: 2 cores (clara em cima/esquerda, escura embaixo/direita) ou 1 cor só.
     - **cor própria**: marque para escolher a cor da borda dessa peça (a cor escolhida é a
       escura; a clara sai dela). Sem marcar, usa os tons escuros da cor principal.
     - **+ outra peça** adiciona (até 5); **×** tira.
   - **Manchas (impurezas)**: cada linha é um tipo de mancha, com a sua cor.
     - **quantas**: quantas manchas desse tipo (0 desliga);
     - **tamanho**: quantos pixels cada mancha tem (varia até 2 para mais ou para menos).
     - **tons**: quantas cores a mancha usa (1 = lisa, até 5). Elas formam o mesmo degradê
       diagonal da pedra: mais clara em cima/esquerda, mais escura embaixo/direita. O tom do
       meio é a cor escolhida.
     - **+ outro tipo de mancha** adiciona uma linha; **×** tira.
     - Mudar a cor de uma mancha recolore essa mancha em todas as opções.
     - Cada mancha fica dentro de uma peça só e nunca cobre a borda nem a divisão entre peças.
     - Se a foto tem mancha (ex.: verde no cobre), a primeira linha pega a cor dela e prefere
       o lugar onde a mancha aparece na foto.

4. **✎ editar pixels** (embaixo da escolhida) abre o editor ao lado, para retocar pixel por pixel:
   - ferramentas: **pincel** (B), **borracha** (E), **conta-gotas** (I) e **balde** (G). O balde
     pinta a área da mesma cor; com **Shift**, troca aquela cor na textura inteira;
   - **botão direito** em qualquer pixel pega a cor dele;
   - escolha a cor no seletor ou clique nas **cores da textura** / **usadas agora há pouco**;
   - **Ctrl+Z** desfaz e **Ctrl+Y** refaz;
   - a edição já vale para baixar e guardar. Depois de editada, a textura não muda mais com os
     seletores de cor, e "Gerar novas" mantém ela como a 1ª opção;
   - **descartar edição** volta para a textura como o gerador fez.
   Em tela larga o editor vira uma 4ª coluna; em tela menor aparece embaixo.
5. **Baixar PNG**: o arquivo já sai com o nome certo (ex.: `raw_copper.png`).
6. **Gostei: guardar como exemplo**: salva a textura em `fontes_extra/`. Ao recarregar a
   página, ela passa a ensinar o estilo também.

## Colocar no mod

Copie o PNG baixado para `textures_true/raw/` e rode o build do mod.
Para retocar no GIMP antes: `./gerador_texturas/paraxcf.sh pasta_com_os_png` cria um `.xcf`
de cada PNG.

## Se algo der errado

| Mensagem | O que fazer |
|---|---|
| "As suas texturas não carregaram" | abra pelo endereço `http://localhost:8765/criar.html`, não pelo arquivo |
| "O servidor já está ligado" (no terminal) | tudo certo, é só abrir o endereço |
| "não abriu essa imagem" | o site da foto bloqueou; salve a foto no computador e arraste |
| "não achei o fundo; usei o meio da foto" | o fundo é muito bagunçado; prefira outra foto |
| a busca falhou | confira a internet; dá para arrastar fotos mesmo assim |
