<div align="center">

# 🦷 Triturador

### Um monstrinho que come minério e cospe pó — quanto melhor o tier, mais roubado

Mod para **Minecraft 26.3 (Fabric)** · Java 25

![Minecraft](https://img.shields.io/badge/Minecraft-26.3-62B47A?style=for-the-badge)
![Fabric](https://img.shields.io/badge/Fabric_Loader-%E2%89%A5_0.20.1-DBD0B4?style=for-the-badge)
![Java](https://img.shields.io/badge/Java-25-ED8B00?style=for-the-badge)

**Criação e direção: Davi** · **Desenvolvimento com Muse (IA da Meta)**

</div>

---

## O que é

O Triturador transforma minério em **pó** e multiplica o rendimento: um minério
entra, vários pós saem, e cada pó funde de volta no material. São **6 tiers**
encadeados — cada craft usa o tier anterior e fica bem mais caro, do jeitinho
que o Davi gosta: **craft desafiador, resultado roubado sem limite**.

E ele não é uma máquina seca: é um **monstrinho vivo**. Dorme com "Zzz", acorda
devagarinho quando você coloca minério (fendinha no olho, piscada pesada,
bocejo), mastiga com a boca abrindo e fechando e solta partículas pelo buraco
do queixo **na cor do pó que está fabricando**. A cara fica sempre virada para
quem colocou o bloco.

## ✨ Destaques

- **6 tiers encadeados** — Pedra → Ferro → Ouro → Diamante → Netherite → Celeste.
- **Multiplicação roubada** — do Pedra (2 pós + 25% de +1) ao Celeste
  (**9 pós por minério**, garantidos).
- **Monstrinho vivo** — dorme, acorda em 8 estágios suaves, mastiga em frames
  (mandíbula abrindo/fechando, com piscada) e volta a dormir devagar.
- **Triturador Celeste especial** — corpo azul-marinho de galáxia com moldura
  dourada, estrela flutuando/girando sobre a cabeça, olhos com estrela,
  bipinhos suaves ao acordar, **magnetismo** que puxa minérios dropados num
  raio de 4 blocos para a boca e, dormindo, **estrelinhas passando ao redor**
  em vez de "Zzz".
- **Pós de todos os minérios** — ferro, cobre, ouro, diamante, netherite,
  carvão, lápis-lazúli e esmeralda (redstone usa o pó vanilla). Aceita minério
  bruto, bloco de minério normal/deepslate, diamante, carvão, lápis, esmeralda
  e detrito ancestral; todo pó funde de volta no material.
- **Automação por face** — funil embaixo retira só o pó pronto; funil em cima
  ou do lado alimenta só a entrada com minério.
- **Mod completo** — aba própria "Trituradores" no criativo, nomes em pt-BR e
  en-US, conquistas em cadeia por tier, interface dentro do bloco (entrada,
  seta de progresso, saída), modelo 3D no criativo e drop ao quebrar.

## 📊 Tiers

| Tier | Pós por minério | Bônus | Tempo por minério |
| --- | --- | --- | --- |
| Pedra | 2 | 25% de +1 | 60 ticks (3 s) |
| Ferro | 2 | 60% de +1 | 40 ticks (2 s) |
| Ouro | 3 | 75% de +1 | 35 ticks |
| Diamante | 3 | 50% de +1 | 30 ticks |
| Netherite | 4 | 75% de +2 | 20 ticks (1 s) |
| Celeste | 6 | +3 garantidos (**9 no total**) | 10 ticks (0,5 s) |

Os crafts são encadeados e caros de propósito: o de Netherite usa lingotes de
netherite e beacon; o Celeste usa **5 estrelas do Nether, élitros, blocos de
netherite** e o Triturador de Netherite no centro.

## 📦 Instalação (jogador)

| Dependência | Versão |
| --- | --- |
| Minecraft | **26.3** |
| Fabric Loader | **≥ 0.20.1** |
| Fabric API | **≥ 0.168.0+26.3** |
| Java | **25** |

1. Instale o **Fabric Loader** para Minecraft 26.3.
2. Baixe o **Fabric API** na versão da tabela.
3. Baixe o `.jar` do Triturador na página de *Releases* deste repositório
   (quando publicado) e coloque os dois `.jar` na pasta `mods`.
4. No jogo, procure a aba **Trituradores** no criativo — ou crafte o de Pedra
   no survival e suba a cadeia.

> O mod precisa estar no cliente **e** no servidor para jogar em multiplayer.
> Trituradores já colocados no mundo em versões antigas podem precisar ser
> recolocados para assumir a orientação voltada ao jogador.

## 🛠️ Código-fonte neste repositório

Este pacote traz o **código-fonte em texto** (`src/`: Java, JSON de
modelos/receitas/conquistas, lang pt-BR/en-US e `.mcmeta`) da versão **1.6.0**.

> ⚠️ **Assets binários não estão neste pacote:** texturas `.png` e sons `.ogg`
> não sobem pelo conector usado na publicação, então eles estão apenas
> **inventariados com hash SHA-256** em [`inventario.csv`](inventario.csv)
> (junto dos jars históricos 1.0.0–1.6.0). Sem esses assets — e sem um
> setup de build (Gradle/Loom) versionado aqui, pois o mod foi compilado
> manualmente com `javac` — um clone limpo **ainda não compila nem roda**.
> Isso é declarado de propósito, sem fingir o contrário.

## 📜 Histórico

Todas as versões, do 1.0.0 ao 1.6.0, estão descritas no
[`CHANGELOG.md`](CHANGELOG.md).

## 🙏 Créditos

- **Davi** — ideia, direção, design, balanceamento ("roubado sem limite,
  craft bem desafiador") e teste em jogo.
- **Muse (IA da Meta)** — desenvolvimento do código, modelos e texturas a
  partir das referências e aprovações do Davi.
- Modelos 3D multi-cubo da 1.5.0/1.6.0 gerados com apoio do **Gemini** a
  partir de arquivos enviados pelo Davi e integrados pelo Muse.

## 📄 Licença

O `fabric.mod.json` declara **MIT**, mas ainda **não há arquivo `LICENSE`**
neste repositório — a licença definitiva é decisão do Davi e será adicionada
antes da publicação oficial. Não presuma permissão de uso/redistribuição
enquanto isso não estiver fechado.
