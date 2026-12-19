# Changelog — Triturador

Todas as versões entregues do mod, da mais nova para a mais antiga.
Datas = data do jar histórico preservado (fuso America/Sao_Paulo).
Descrições reconstruídas da memória do projeto e da skill `davi_mods`;
onde o registro não nomeia o detalhe, isso é declarado — nada inventado.

## [1.6.0] - 2026-12-10

### Adicionado
- **Mastigação de verdade nos 6 tiers**: frames de mastigação
  (`chew_frame` 0–7) com a mandíbula abrindo e fechando em ciclo contínuo,
  cada tier no seu ritmo, com piscada no meio do ciclo.
- Estrela do Triturador Celeste **girando e flutuando** durante a mastigação.

### Mantido
- Dormindo/acordando em estágios, GUI, funis por face, crafts, partículas
  do queixo e magnetismo do Celeste.

### Limites declarados na entrega
- Animação por 8 frames, sem interpolação suave; estrela parada fora da
  mastigação. Compilado/validado (179 JSONs, jar com 322 arquivos),
  **sem teste em jogo** registrado na época.

## [1.5.0] - 2026-12-10

### Alterado
- **Modelos 3D multi-cubo novos nos 6 tiers** (Pedra 36, Ferro 40, Ouro 44,
  Diamante 45, Netherite 47 e Celeste 55 cubos), gerados com apoio do Gemini
  a partir de arquivo enviado pelo Davi, com texturas 128×128 e a estrela do
  Celeste separada.
- Estágios dormindo/acordando e todas as mecânicas preservados.

### Limites declarados na entrega
- Mandíbula aberta parada ao mastigar (corrigido na 1.6.0) e estrela do
  Celeste sem girar/flutuar sozinha. Compilado/validado, sem teste em jogo
  registrado na época; orientação/escala finais aguardavam print do Davi.

## [1.4.0] - 2026-12-07

### Adicionado
- **Triturador Celeste especial** (prévia aprovada pelo Davi, com o acréscimo
  dele das estrelinhas no sono): corpo azul-marinho de galáxia com moldura
  dourada, olhos com estrela no brilho, estrela/halo de partículas flutuando
  e girando sobre a cabeça, bipinhos suaves ao acordar, faíscas azuis junto
  às partículas do queixo e **magnetismo** puxando minérios dropados num raio
  de 4 blocos para a boca.
- No sono, o Celeste **não tem "Zzz"**: estrelinhas de partícula passam ao
  redor dele.

> Contexto: o Davi testou a 1.3.0 em jogo e disse que "ficou incrível",
> pedindo algo diferente/especial para o Celeste.

## [1.3.0] - 2026-12-07

### Adicionado
- **Monstrinho vivo de verdade**: dorme com "Zzz", **acorda suave em
  8 estágios** ao colocar minério (manualmente ou por funil) — mexe ainda
  dormindo, fendinha no olho, piscada pesada, bocejo — mastiga em seguida e
  volta a dormir devagar ao terminar ou com a saída cheia.
- **Cara sempre virada para o jogador** que colocou o bloco, em qualquer lado.
- **Buraco no queixo** soltando partículas na cor do pó fabricado.
- Dentes alinhados pixel a pixel (5 dentes simétricos), sem nariz.

### Corrigido
- Modelo torto da 1.2.0: corpo recuado + camada superior passando do bloco
  viraram **cubo cheio alinhado no esquadro**.

> Aviso da época: trituradores já colocados no mundo podiam precisar ser
> recolocados para assumir a orientação voltada ao jogador.

## [1.2.0] - 2026-12-07

### Alterado
- **Nasce o monstrinho**: depois de rejeitar os primeiros esboços, o Davi
  escolheu o conceito compacto de criaturinha que come minério e faz pó.
  Corpo alto em camadas, olhos pequenos, boca enorme com dentes, mastigação
  leve (boca abrindo/fechando só um pouco) e pó saindo embaixo.
- **Novo tier Ouro** (6 tiers no total): craft com blocos de ouro ao redor do
  Triturador de Ferro; o de Diamante passa a usar o de Ouro. Conquista do
  Ouro entra na cadeia.

## [1.1.5] - 2026-12-07

### Corrigido
- **Automação por face**: funil embaixo retira **só o pó pronto** (antes
  puxava também do input); funil em cima ou do lado alimenta só a entrada
  com minério, igual à fornalha.

## [1.1.4] - 2026-12-07

### Corrigido
- Receita do **Triturador Celeste reescrita** (5 estrelas do Nether, élitros,
  blocos de netherite e Triturador de Netherite no centro), pois o Davi
  apontou que ela não aparecia dentro do jogo.

### Adicionado
- **Modelo 3D na aba do criativo** para os trituradores.

## [1.1.3] - 2026-12-07

### Corrigido
- Texturas do bloco com **pontos transparentes**: bloco marcado como
  não-oclusivo e faces do modelo fechadas.
- Receitas revalidadas no formato do Minecraft 26.3 (o Davi não encontrava
  craft no survival/JEI) e **loot table** adicionada para o bloco dropar ao
  quebrar no survival.

## [1.1.2] - 2026-12-07

### Alterado
- Texturas/modelo dos blocos refeitos a partir de referência do Davi: modelo
  de máquina em camadas (base larga ventilada, meio recuado com janela
  laranja quente, topo menor com detalhe central), cada tier na sua cor de
  metal/detalhe.

### Corrigido
- Nome no criativo: mostrava `ITEM.TRITURADOR.CELESTIAL_CRUSHER`; passou a
  mostrar **"Triturador Celeste"** (faltava a chave de nome do item, só havia
  a do bloco).

## [1.1.1] - 2026-12-07

> ⚠️ **Detalhe não nomeado no registro:** o jar `triturador-1.1.1+26.3.jar`
> existe e está inventariado, mas a memória do projeto não registra o número
> 1.1.1 explicitamente. Entre a 1.1.0 e a 1.1.2 houve, registrado sem número
> de versão, o **refazimento das texturas dos 8 pós** (ferro, cobre, ouro,
> diamante, netherite, carvão, lápis-lazúli e esmeralda) em pixel art 16×16
> estilo vanilla, a partir da correção do Davi de que as imagens enviadas
> eram **referência, não textura pronta**. É provável que esse refazimento
> seja a 1.1.1, mas isso **não está confirmado** — declarado aqui sem
> inventar certeza.

## [1.1.0] - 2026-12-07

### Adicionado
- **Aba própria "Trituradores"** no criativo, nomes bonitinhos e
  **6 conquistas** ("Quebrando os limites", "Indústria caseira",
  "Brilha mais", "Pesado de verdade", "Roubado demais" e "Virando pó").
- **Interface dentro do bloco**: slot de entrada, seta de progresso e slot
  de saída.
- **Pós de todos os minérios**: ferro, cobre, ouro, diamante, netherite,
  carvão, lápis-lazúli e esmeralda (redstone usa o pó vanilla). Aceita
  minério bruto, blocos de minério normais/deepslate, diamante, carvão,
  lápis, esmeralda e detrito ancestral; todo pó funde de volta no material.

> Nota da época: as texturas dos pós usaram inicialmente as imagens enviadas
> pelo Davi; ele corrigiu que eram só referência (ver 1.1.1).

## [1.0.0] - 2026-12-07

### Adicionado
- Primeira versão: **5 tiers encadeados** (Pedra, Ferro, Diamante, Netherite
  e Celeste), cada craft usando o tier anterior e ficando mais caro, com
  velocidade crescente.
- Rendimento: Pedra 2 pós + 25% de +1; Ferro 2 + 60% de +1; Diamante
  3 + 50% de +1; Netherite 4 + 75% de +2; Celeste 6 + 3 garantidos
  (**9 por minério**).
- Craft do Celeste com 5 estrelas do Nether, élitros e blocos de netherite;
  o de Netherite com lingotes de netherite e beacon.
