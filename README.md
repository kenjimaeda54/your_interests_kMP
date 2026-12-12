# Your Interests

**Descubra o que há por perto — e encontre exatamente o que procura.**

Your Interests é um aplicativo **Kotlin Multiplatform (KMP)** de descoberta de pontos de interesse. Ele transforma a localização do usuário em um mapa vivo de lugares próximos, permite buscar por nome, categoria ou telefone e mantém um perfil com foto e dados básicos. É um projeto de portfólio que reúne, em um único app, autenticação, mapa, busca, câmera, banco local, nuvem e animações — com a lógica de negócio compartilhada entre Android e iOS.

### O que o app faz, na prática

1. **Abre e reconhece o usuário.** Uma splash animada (Lottie) dá boas-vindas. Em seguida, o app verifica se existe sessão ativa no Supabase: se houver, vai direto para o app; se não houver, abre o cadastro.
2. **Faz login sem senha.** O usuário informa o número de telefone e recebe um código por SMS. O app envia o código e valida automaticamente ao completar os 6 dígitos — não é preciso apertar "Enter". Tudo isso usa o Supabase Auth.
3. **Cria o perfil.** O usuário tira uma foto com a câmera e digita o nome. A imagem sobe para o bucket `profiles` do Supabase e os dados vão para a tabela `users`, com espelho no banco local (SQLDelight) para funcionar offline.
4. **Mostra o mapa.** A tela inicial traça um pin na localização atual e desenha, sobre o mapa do Mapbox, os pontos de interesse próximos. Cada lugar aparece com o ícone da sua categoria (restaurante, café, museu, cinema...) e o nome, com cores escolhidas para garantir leitura sobre o mapa.
5. **Busca lugares.** O campo de busca traz primeiro os pontos próximos; ao digitar (por exemplo, "pizza"), consulta a Foursquare Places API e filtra em tempo real por nome, categoria ou telefone.
6. **Abre detalhes.** Ao tocar em um lugar, uma tela de detalhes com transição compartilhada mostra as informações e permite visualizar o ponto no mapa.
7. **Exibe o perfil.** A última aba mostra a foto, o nome e o telefone do usuário — inclusive após reiniciar o app, pois o código busca o dado no Supabase quando o banco local está vazio.

### Por que o projeto existe

O objetivo é resolver um problema comum de forma elegante: **"o que tem perto de mim e como encontro isso rápido?"**. Em vez de exigir que o usuário navegue entre vários apps, o Your Interests reúne localização, descoberta e busca em uma experiência só. Para quem desenvolve, é também um laboratório completo: integra serviços externos (Supabase, Mapbox, Foursquare), lida com permissões de GPS e câmera, sincroniza dados locais e remotos e mantém uma interface consistente em duas plataformas.

### Destaques técnicos

- **Arquitetura multiplataforma real:** modelos, repositórios, view models, clients de rede e banco local ficam no módulo `shared`; Android (Compose) e iOS (SwiftUI) consomem essa mesma camada.
- **Auth moderna:** login por telefone com OTP, sem senha, usando números de teste gratuitos em desenvolvimento.
- **Mapa com dados próprios:** o estilo do Mapbox Studio remove os POIs padrão para que apenas os lugares vindos da Foursquare apareçam — sem duplicidade.
- **Busca conectada:** migração para a Places API nova do Foursquare, usando os ícones de categoria da própria resposta para evitar um endpoint pago.
- **Resiliência:** o perfil é recuperado do Supabase quando o banco local está vazio, evitando tela em branco após reininstalações.
- **Acessibilidade visual:** cores de alto contraste nos markers e labels, validadas com screenshots reais.

> **Histórico:** projeto construído em **30 de julho de 2024**  e evoluído 12 dezembro 2026. A camada de domínio, dados e view models é compartilhada no módulo `shared`; a interface é nativa em Compose Multiplatform (Android) e SwiftUI (iOS).

- Publicação: [LinkedIn](https://www.linkedin.com/feed/update/urn:li:activity/7239980687372521473/)
- Repositório iOS relacionado: [todo_sophisticated_swiftUi](https://github.com/kenjimaeda54/todo_sophisticated_swiftUi)

---

## Sumário

1. [Funcionalidades](#funcionalidades)
2. [Arquitetura e tecnologias](#arquitetura-e-tecnologias)
3. [Telas (screenshots)](#telas-screenshots)
4. [Como compilar e rodar](#como-compilar-e-rodar)
5. [Chaves e credenciais necessárias](#chaves-e-credenciais-necessárias)
6. [Configuração do Supabase (plano gratuito)](#configuração-do-supabase-plano-gratuito)
7. [Migração para um novo projeto Supabase](#migração-para-um-novo-projeto-supabase)
8. [Notas de implementação](#notas-de-implementação)
9. [Mapbox e Foursquare: o que precisa ser atualizado](#mapbox-e-foursquare-o-que-precisa-ser-atualizado)
10. [Modernização e melhorias com IA (OpenCode + MCP)](#modernização-e-melhorias-com-ia-opencode--mcp)

---

## Funcionalidades

- **Splash animada** com Lottie ao abrir o app.
- **Login por telefone** com código OTP via Supabase Auth (`signInWith(OTP)` / `verifyPhoneOtp`).
- **Cadastro de perfil**: foto tirada pela câmera + nome, gravados no Supabase (tabela `users` e bucket `profiles`).
- **Mapa (Nearby)** com pontos de interesse próximos e ícones de categoria vindos da Foursquare Places API.
- **Busca** de lugares por nome, categoria ou telefone.
- **Detalhes do lugar** e **Perfil** do usuário.
- Navegação inferior com três abas: Mapa, Busca e Perfil.

---

## Arquitetura e tecnologias

| Camada | Tecnologia |
|---|---|
| Multiplatform | Kotlin Multiplatform, Kotlin 2.0.0 |
| Android UI | Jetpack Compose / Compose Multiplatform |
| iOS UI | SwiftUI |
| Injeção de dependência | Koin 3.5.6 |
| Rede | Ktor 2.3.12 (Foursquare), supabase-kt 2.6.0 |
| Banco/Auth/Storage | Supabase (Postgres/PostgREST, GoTrue, Storage) |
| Banco local | SQLDelight 2.0.0 |
| Mapa | Mapbox Maps Compose 11.5.1 |
| Animação | Lottie Compose 6.5.0 |
| Imagens | Coil 2.7.0 |
| Build | Gradle 8.7, AGP 8.5.1 |

Módulos:
- `shared/` — código comum (modelos, repositórios, view models, clients, SQLDelight).
- `androidAppYourInterests/` — app Android.
- `iosAppYourInterests/` — app iOS.

---

## Telas (screenshots)

Os prints abaixo foram capturados no emulador Android e estão em [`docs/screenshots/`](docs/screenshots/).

| Fluxo | Print |
|---|---|
| Login | ![Login](docs/screenshots/01-login.png) |
| Código SMS (OTP) | ![OTP](docs/screenshots/02-otp.png) |
| Cadastro | ![Cadastro](docs/screenshots/03-cadastro.png) |
| Nome | ![Nome](docs/screenshots/04-cadastro-nome.png) |
| Cadastro preenchido | ![Preenchido](docs/screenshots/05-cadastro-preenchido.png) |
| Câmera | ![Câmera](docs/screenshots/06-camera.png) |
| Mapa com pontos de interesse | ![Mapa](docs/screenshots/07-taba-mapa.png) |
| Busca (pontos próximos) | ![Busca](docs/screenshots/08-taba-busca.png) |
| Busca filtrada ("pizza") | ![Busca pizza](docs/screenshots/08b-taba-busca-pizza.png) |
| Perfil | ![Perfil](docs/screenshots/09-taba-perfil.png) |

> As labels dos pontos no mapa usam fundo amarelo e os ícones de categoria são tingidos de azul para garantir contraste com o estilo de mapa escuro e com os nomes de rua brancos.

---

## Como compilar e rodar

### Pré-requisitos

- **JDK 17**
- **Android SDK** com `platforms/android-34` e `build-tools 34.0.0`
- **Gradle 8.7** (via `./gradlew`, baixado automaticamente)
- **Docker Desktop** — necessário apenas se você for usar o Supabase CLI para dumps (ver [migração](#migração-para-um-novo-projeto-supabase))
- `psql` (PostgreSQL client) — mesmo caso do Docker
- Para iOS: macOS, Xcode e CocoaPods

### Passos

1. Crie o arquivo `local.properties` na raiz (ele é ignorado pelo git):

```properties
sdk.dir=/caminho/para/Android/sdk
ACCESS_TOKEN_MAP=pk.SEU_TOKEN_PUBLICO_MAPBOX
API_KEY=SUA_CHAVE_FOURSQUARE
SUPABASE_KEY=SUA_ANON_KEY_SUPABASE
```

2. Compile e instale:

```bash
./gradlew :androidAppYourInterests:assembleDebug
adb install -r androidAppYourInterests/build/outputs/apk/debug/androidAppYourInterests-debug.apk
```

> `gradle.properties` contém `MAPBOX_DOWNLOADS_TOKEN`, um token **secreto** usado apenas para baixar o SDK do Mapbox durante o build. Ele não vai no app.

---

## Chaves e credenciais necessárias

O projeto precisa de **quatro** configurações distintas. Nunca commite valores reais: `local.properties` e `gradle.properties` com segredos devem ficar fora do controle de versão.

| Chave | Onde fica | Onde é usada | Como obter |
|---|---|---|---|
| `API_KEY` | `local.properties` | Header `Authorization` da Foursquare Places API (busca e POIs do mapa) | [Foursquare Developers](https://foursquare.com/developers/) → criar um projeto e um **Service API Key** |
| `ACCESS_TOKEN_MAP` | `local.properties` | Renderização do mapa em runtime (`BuildConfig.ACCESS_TOKEN_MAP`) | [Mapbox](https://account.mapbox.com/access-tokens/) → token **público** (`pk.`) |
| `SUPABASE_KEY` | `local.properties` | Auth, banco e storage (`BuildConfig.SUPABASE_KEY`) | Supabase → Project Settings → API → **anon key** |
| `MAPBOX_DOWNLOADS_TOKEN` | `gradle.properties` | Download do SDK do Mapbox no build | [Mapbox](https://account.mapbox.com/access-tokens/) → token **secreto** (`sk.`) |

### Foursquare: migração para a Places API nova

O app usa a **Places API nova** (`places-api.foursquare.com`). O endpoint antigo `/v3/places/...` foi descontinuado e responde `410 Gone`. O client envia os headers:

```kotlin
append("Authorization", "Bearer $apiKey")
append("X-Places-Api-Version", "2025-06-17")
```

Os ícones de categoria vêm dentro da própria resposta de `/places/search` (`categories[].icon`), montados como `prefix + "64" + suffix`. Isso evita o endpoint `/places/{id}/photos`, que é **Premium** e exige créditos pagos.

> Conta gratuita do Foursquare: **500 chamadas Places Pro por mês**. Os endpoints usados pelo app são Pro, então funcionam no plano free. Não use o endpoint de fotos se não quiser pagar créditos.

---

## Configuração do Supabase (plano gratuito)

O app depende de três recursos do Supabase:

| Recurso | Nome | Finalidade |
|---|---|---|
| Tabela | `public.users` | Dados do perfil |
| Bucket | `profiles` (público) | Foto de perfil (`{phone}.jpg`) |
| Auth | Phone / OTP por SMS | Login do usuário |

### SQL da tabela

```sql
create table public.users (
  id bigint generated by default as identity primary key,
  name text not null default '',
  phone text not null unique,
  "photoUrl" text not null default ''
);

alter table public.users enable row level security;

create policy "users_select_all" on public.users for select using (true);
create policy "users_insert_all" on public.users for insert with check (true);
```

> Atenção ao `"photoUrl"`: o app envia a coluna em camelCase. Se você criar `photoUrl` sem aspas, o PostgreSQL converte para `photourl` e o PostgREST responde `PGRST204: Could not find the 'photoUrl' column`. Use aspas duplas, como acima.

### Bucket de fotos

Crie um bucket público chamado `profiles` e adicione policies de leitura e upload para `storage.objects` com `bucket_id = 'profiles'`.

### OTP gratuito para desenvolvimento

O Supabase permite cadastrar **números de teste com código fixo**, sem enviar SMS real:

1. Dashboard → **Authentication → Sign In / Providers → Phone** → habilite.
2. Em **Test Phone Numbers and OTPs**, cadastre por exemplo:

```text
5511999999999=123456
```

3. Defina uma data de validade futura em **Test OTPs Valid Until**.
4. No app, use `11999999999` (o app envia `+55` + número) e o código `123456`.

Isso funciona **sem configurar Twilio** e sem custo. Em produção, configure um provedor SMS real e remova os números de teste.

---

## Migração para um novo projeto Supabase

Use este procedimento se o projeto atual for pausado, excluído ou ficar inválido.

### 1. Antes de tudo

No projeto antigo, pegue:

- **Database password** (Database → Settings).
- **Connection string** (botão Connect; use a **Session pooler** se sua rede não tiver IPv6).
- Se usa **Vault/pgsodium**, copie a **root key** antes de pausar/deletar:

```bash
export OLD_PROJECT_REF="<ref_antigo>"
export SUPABASE_ACCESS_TOKEN="<personal_access_token>"
curl "https://api.supabase.com/v1/projects/$OLD_PROJECT_REF/pgsodium" \
  -H "Authorization: Bearer $SUPABASE_ACCESS_TOKEN"
```

> A API só devolve a chave de projetos **ativos**. Depois que o projeto é pausado/removido, a chave e os dados criptografados não podem mais ser recuperados.

### 2. Backup com Supabase CLI

Instale a [Supabase CLI](https://supabase.com/docs/guides/local-development/cli/getting-started), o Docker Desktop e `psql`. Autentique com `supabase login` e rode:

```bash
supabase db dump --remote="[CONNECTION_STRING_ANTIGA]" -f roles.sql --role-only
supabase db dump --remote="[CONNECTION_STRING_ANTIGA]" -f schema.sql
supabase db dump --remote="[CONNECTION_STRING_ANTIGA]" -f data.sql \
  --use-copy --data-only -x "storage.buckets_vectors" -x "storage.vector_indexes"
```

### 3. Crie o projeto novo

```bash
supabase projects create "Your Interests" \
  --org-id <seu_org_id> \
  --db-password "<senha_forte>" \
  --region sa-east-1 \
  --yes
```

Em plano gratuito, **não** passe `--size` (tamanho de instância exige plano pago).

### 4. Restore

```bash
psql \
  --single-transaction \
  --variable ON_ERROR_STOP=1 \
  --file roles.sql \
  --file schema.sql \
  --command 'SET session_replication_role = replica' \
  --file data.sql \
  --dbname "[CONNECTION_STRING_NOVA]"
```

Se usar Vault, copie a root key para o projeto novo com a API `PUT /v1/projects/<novo_ref>/pgsodium` (veja a [documentação oficial](https://supabase.com/docs/guides/platform/migrating-within-supabase/backup-restore)).

### 5. Depois do restore

O dump **não copia**:

- **Storage objects** (apenas metadata dos buckets) — use o script de migração da doc oficial.
- **Auth settings e API keys** — reconfigure Phone/OTP e pegue as novas chaves.
- **Extensões e configurações de projeto**.

Atualize no app:

- `SupabaseImplementation.kt` → `supabaseUrl` com o novo ref.
- `local.properties` → `SUPABASE_KEY` com a nova anon key.

> **Caso real deste projeto:** o projeto original ficou pausado por mais de 400 dias e a API recusou a reativação (`Project has been paused for more than 400 days and cannot be restored`). Como não havia backup próprio, os dados antigos foram considerados perdidos e o projeto foi recriado do zero com o SQL acima. O App continua funcional; apenas os registros antigos não voltaram.

---

## Notas de implementação

Trechos e decisões que já faziam parte do projeto:

### Bearer token no Ktor

```kotlin
class KtorApiImplementation() : KtorApi {
    private val apiKey = BuildConfig.API_KEY
    private val apiURl = "https://places-api.foursquare.com"

    override val client = HttpClient {
        defaultRequest {
            url(apiURl)
            url { protocol = URLProtocol.HTTPS }
            headers {
                append("Authorization", "Bearer $apiKey")
                append("X-Places-Api-Version", "2025-06-17")
            }
        }
        install(ContentNegotiation) {
            json(Json { ignoreUnknownKeys = true; isLenient = true; prettyPrint = true })
        }
    }
}
```

### Marcadores no mapa

Com Mapbox, usar `LazyColumn` com valores opcionais dentro de `ViewAnnotation` pode gerar erro de `LayoutNode`. Por isso os POIs são desenhados com `forEach`:

```kotlin
dataPlaces.forEach { place ->
    ViewAnnotation(options = viewAnnotationOptions {
        allowOverlap(false)
        geometry(Point.fromLngLat(place.places.geocode.longitude, place.places.geocode.latitude))
    }) {
        // ícone da categoria (Coil) + label
    }
}
```

Para listas muito grandes, `forEach` não é ideal — avalie uma solução virtualizada.

### Navegação e ViewModels compartilhadas

Stacks e bottom tabs usam `NavHostController` com estilos de pilha diferentes. Para buscar uma ViewModel "pai":

```kotlin
composable(StackScreens.DetailsPlace.name + "/{fsqId}") {
    val parent = remember(it) { navController.getBackStackEntry(BottomBarScreen.Search.route) }
    val vm = viewModel<SearchPlacesByQueryViewModel>(parent)
    // ...
}

navController.navigate(BottomBarScreen.NearbyInterests.route) {
    popUpTo(StackScreens.SplashScreen.name) { inclusive = true }
}
```

Ao passar dados por rotas, use tipos simples (String, Int), nunca objetos complexos.

### iOS

- Lottie (Airbnb) funciona nas duas plataformas.
- Mapbox no iOS foi substituído por Apple Maps para reduzir complexidade; o código comentado permanece.
- Para navegação sem stack, o projeto usa um `ObservableObject` (`NavigationGraph`) trocando o `switchView`.
- `UIViewRepresentable` é usado para integrar bibliotecas sem suporte nativo ao SwiftUI.

---

## Mapbox e Foursquare: o que precisa ser atualizado

Estes dois serviços são os que mais frequentemente exigem manutenção. A seção abaixo resume o estado atual e o que fazer quando algo parar de funcionar.

### Mapbox

**Versão atual:** `mapbox-compose = "11.5.1"` (`gradle/libs.versions.toml`).

**Tokens (dois, com finalidades diferentes):**

| Token | Tipo | Onde fica | Uso |
|---|---|---|---|
| `MAPBOX_DOWNLOADS_TOKEN` | secreto (`sk.`) | `gradle.properties` | Autentica o download do SDK no build Gradle |
| `ACCESS_TOKEN_MAP` | público (`pk.`) | `local.properties` | Inicializa o mapa em runtime (`BuildConfig.ACCESS_TOKEN_MAP`) |

> O app usa o token secreto **apenas para compilar**. Se ele expirar, o build falha ao resolver as dependências do Mapbox; se o público expirar, o mapa abre em branco. São tokens diferentes — não troque um pelo outro.

**Estilo do mapa:** o app usa um estilo customizado do Mapbox Studio:

```kotlin
MapStyle(style = "mapbox://styles/kenjimaeda/clzu6cgv300qe01pd35jr9y81")
```

Esse estilo foi criado para remover os POIs padrão do Mapbox e deixar apenas os markers vindos da Foursquare. Se o estilo for apagado ou o dono perder o acesso, o mapa volta a mostrar os lugares padrão e pode duplicar os pins. Para alterar cores, ruas ou editar o estilo, use o [Mapbox Studio](https://studio.mapbox.com/).

**Checklist de atualização:**
1. Renove os tokens em [account.mapbox.com/access-tokens](https://account.mapbox.com/access-tokens/).
2. Atualize `mapbox-compose` em `libs.versions.toml` e sincronize o Gradle.
3. Se o mapa ficar vazio, confira `ACCESS_TOKEN_MAP` e o `logcat` (erros `401 Unauthorized`).
4. Se o build falhar, confira `MAPBOX_DOWNLOADS_TOKEN`.

### Foursquare Places API

**Estado anterior (quebrado):** o app chamava `https://api.foursquare.com/v3/places/...`. Esse host/endpoint foi **descontinuado** e responde `410 Gone` com a mensagem *"This endpoint is no longer supported"*.

**Estado atual (migrado):** o app usa a API nova:

```text
Host:    https://places-api.foursquare.com
Search:  /places/search?query=...&ll=lat,lon
Headers: Authorization: Bearer <API_KEY>
         X-Places-Api-Version: 2025-06-17
```

**O que mudou no código:**

| Antigo (v3) | Novo |
|---|---|
| `/v3/places/search` | `/places/search` |
| `/v3/places/nearby` | `/places/search` (endpoints unificados) |
| `/v3/places/{id}/photos` | removido (Premium) |
| `fsq_id` | `fsq_place_id` |
| `geocodes.main.latitude/longitude` | `latitude` / `longitude` direto |
| Foto via endpoint separado | `categories[].icon` na própria busca |

**Por que o endpoint de fotos foi removido:** `/places/{id}/photos` é um endpoint **Premium**. Mesmo com uma chave válida, a conta sem créditos responde `429` (*"no API credits remaining"*). Como o ícone da categoria já vem em `categories[].icon` na resposta da busca, o app usa esse campo e monta a URL como `prefix + "64" + suffix` — tamanhos como `64`, `88` e `100` funcionam; `original` retorna `403`.

**Plano gratuito:** a conta free permite **500 chamadas Places Pro por mês**. Os endpoints usados (`/places/search`) são Pro, então o app funciona sem pagar — desde que não se use o endpoint de fotos.

**Checklist de atualização:**
1. Gere uma **Service API Key** em [foursquare.com/developers](https://foursquare.com/developers/).
2. Coloque a chave **sem** o prefixo `Bearer` em `local.properties` (`API_KEY=...`); o código adiciona o prefixo.
3. Se a busca retornar `401`, a chave está inválida; se retornar `429`, a cota mensal acabou.
4. Nunca reative o endpoint `/v3` — ele não existe mais.

---

## Modernização e melhorias com IA (OpenCode + MCP)

Este README e o código passaram por uma rodada de manutenção assistida por IA, usando **OpenCode** como agente de coding e ferramentas **MCP** (mobile, Supabase CLI, Context7 para documentação, filesystem e shell). O objetivo foi demonstrar, na prática, o uso de IA para evoluir um produto real — da infraestrutura ao controle de qualidade.

### O que foi feito

**1. Supabase e infraestrutura**
- Criação de um novo projeto Supabase via CLI após a perda do original pausado.
- Recriação da tabela `users`, do bucket `profiles` e das policies.
- Configuração do Auth por telefone com número de teste e OTP fixo.
- Correção do schema: coluna `photoUrl` renomeada com aspas para casar com o camelCase enviado pelo app.

**2. Correções de código**
- **OTP automático**: o `ConfirmCodeScreen` agora usa o sinal `isComplete` do `OtpTextField` e valida ao completar 6 dígitos, sem exigir que o usuário pressione "Done".
- **Perfil** (`UserRepository`): fallback que, quando o banco local está vazio, busca o usuário no Supabase usando o telefone da sessão autenticada (`awaitInitialization()` + `currentUserOrNull()`).
- **Migração Foursquare**: troca do endpoint legado `/v3` (410 Gone) pela Places API nova, com headers `Bearer` e `X-Places-Api-Version`.
- **Ícones de categoria**: remoção do endpoint Premium de fotos; os ícones agora vêm na resposta da busca, com tamanho `64` (o sufixo `original` retornava 403).
- **Contraste visual**: labels amarelas e ícones azuis no mapa e na busca, validados por screenshot.

**3. Verificação com dispositivo real (MCP mobile)**
- Instalação e navegação no emulador via ferramenta mobile MCP e `adb`.
- Correção do DNS do emulador (`private_dns_mode off` + `-dns-server 8.8.8.8,1.1.1.1`), que impedia o app de resolver o Supabase.
- Ajuste da localização simulada para São Paulo (Av. Paulista), região com pontos de interesse para validar o mapa e a busca.
- Captura dos 10 screenshots que documentam o fluxo completo.

**4. Qualidade**
- Code review das mudanças, com detecção e correção de um problema real: dois repositórios ainda chamavam métodos removidos (`fetchPhotos`/`toPhotoPlacesModel`), que só passava no build por cache. Recompilação forçada com `--rerun-tasks` confirmou `BUILD SUCCESSFUL`.

### Ferramentas usadas

| Ferramenta | Uso |
|---|---|
| OpenCode (agente) | Edição de código, compilação, validação e documentação |
| MCP mobile | Leitura de tela, toques, digitação e screenshots no emulador |
| Supabase CLI | Criação e configuração do projeto novo |
| Context7 | Consulta de documentação (supabase-kt, Foursquare, Compose) |
| Filesystem / Shell | Leitura e escrita de arquivos, Gradle, adb, curl, psql |

> Este projeto mostra como IA pode acelerar tarefas que normalmente consumiriam bastante tempo: diagnosticar falhas de runtime, migrar APIs descontinuadas, configurar serviços e ainda gerar a documentação visual com evidências reais do app funcionando.


