# Auditoria de segredos — triturador

Data: 2026-12-19 (America/Sao_Paulo)
Escopo: todos os arquivos de texto do pacote `repo/` (src copiado, README,
CHANGELOG, inventario.csv, .gitignore), antes da publicação. Nada foi
publicado nesta preparação.

Método: grep por padrões de segredo (atribuições de password/secret/api_key/
token, private key, tokens do GitHub, chaves de API de provedores,
`Bearer ...`). Valores nunca são copiados para este relatório — só
arquivo/linha/padrão, se houver ocorrência.

Resultado: **LIMPA — 0 ocorrências**

Nenhum padrão de segredo encontrado nos arquivos de texto do pacote.

Observação: binários (jars históricos, `.png`, `.ogg`) não estão no pacote;
constam só no `inventario.csv` com SHA-256.
