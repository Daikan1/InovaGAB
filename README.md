# InovaGAB 💡

Aplicativo Android para **gestão de inovação corporativa**, com controle de acesso por perfil (Operador, Gestor e Líder), cadastro de ideias, projetos, dashboard analítico e orientações estratégicas.

Projeto acadêmico — FIAP 2026.

---

## O que faz

InovaGAB é uma plataforma mobile que estrutura o funil de inovação dentro de uma organização. Cada perfil de usuário tem acesso a funcionalidades específicas, garantindo governança no processo de inovação.

**Telas e funcionalidades:**

| Tela | Descrição |
|---|---|
| **Login** | Autenticação por e-mail e senha com controle de perfil |
| **Home** | Painel principal com menu de navegação por perfil |
| **Ideias** | Registro e visualização de ideias inovadoras |
| **Projetos** | Gestão de projetos de inovação (Gestor e Líder) |
| **Dashboard** | Indicadores e métricas de inovação (apenas Líder) |
| **Orientações** | Guias e diretrizes estratégicas da organização |

---

## Tecnologias

- **Linguagem:** Kotlin
- **SDK mínimo:** API 26 (Android 8.0) | Target: API 34 (Android 14)
- **UI:** Material Design 3 + ConstraintLayout + RecyclerView
- **Rede:** OkHttp 4 + org.json
- **Navegação:** Navigation Component

---

## Perfis de acesso

| Perfil | Acesso |
|---|---|
| **Operador** | Ideias + Orientações |
| **Gestor** | Ideias + Projetos + Orientações |
| **Líder** | Acesso total (Ideias + Projetos + Dashboard + Orientações) |

---

## Como rodar

### Pré-requisitos

- [Android Studio](https://developer.android.com/studio) Hedgehog ou superior
- Android SDK API 26+

### Passos

```bash
git clone https://github.com/Daikan1/InovaGAB.git
cd InovaGAB
```

1. Abra o projeto no **Android Studio**
2. Aguarde o sync do Gradle
3. Conecte um dispositivo ou inicie um emulador (API 26+)
4. Clique em **Run ▶**

### Credenciais de demonstração

O app usa autenticação local (sem backend). Use um dos logins abaixo para testar:

| Perfil | E-mail | Senha |
|---|---|---|
| Operador | `operador@gab.com` | `123456` |
| Gestor | `gestor@gab.com` | `123456` |
| Líder | `lider@gab.com` | `123456` |

> Estes são dados demo para fins acadêmicos. Não há backend ou serviço de autenticação real.

---

## Estrutura do projeto

```
InovaGAB/
├── app/
│   └── src/main/
│       ├── java/com/fiap/inovagab/
│       │   ├── MainActivity.kt       # Login com controle de perfil
│       │   ├── HomeActivity.kt       # Menu principal por perfil
│       │   ├── IdeiasActivity.kt     # Cadastro de ideias
│       │   ├── ProjetosActivity.kt   # Gestão de projetos
│       │   ├── DashboardActivity.kt  # Indicadores e métricas
│       │   └── OrientacoesActivity.kt
│       └── res/
│           ├── layout/               # Layouts XML
│           └── values/               # Cores, strings, temas
├── build.gradle.kts
└── local.properties                  # ← gerado localmente, não commitado
```

---

## Autor

**Luiz Alberto Silva de Santana** — RM565199  
FIAP — 2026
