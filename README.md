<h1 align="center">🪄 MagicFolder</h1>

<p align="center">
  <em>CRUD funcional com Jetpack Compose e arquitetura MVVM</em><br><br>
  <img src="https://img.shields.io/badge/Kotlin-2.0-blueviolet?logo=kotlin&logoColor=white" />
  <img src="https://img.shields.io/badge/Android%20Studio-Giraffe🐘-3DDC84?logo=androidstudio&logoColor=white" />
  <img src="https://img.shields.io/badge/Jetpack%20Compose-%F0%9F%92%8C-blue?logo=jetpackcompose&logoColor=white" />
  <img src="https://img.shields.io/badge/Material%203-%F0%9F%8C%9F-lightgrey" />
</p>

---

📱 **MagicFolder** é um aplicativo Android desenvolvido em **Kotlin** com **Jetpack Compose**, que simula um catálogo interativo de cartas de *Magic: The Gathering*.  
Permite **criar, visualizar, editar e excluir cartas**, além de manter uma **lista de desejos (wishlist)** — tudo com interface moderna, responsiva e baseada em Material 3.

---

## 🚀 Funcionalidades

- ✅ Cadastro de cartas com nome, custo de mana, tipo e cores  
- ✅ Listagem completa de cartas salvas  
- ✅ Edição e exclusão de cartas  
- ✅ Adição de cartas à **Wishlist**  
- ✅ Interface moderna feita com **Jetpack Compose**  
- ✅ Estrutura **MVVM (Model–View–ViewModel)**  
- ✅ Código limpo e totalmente em **Kotlin**

---

## 🧱 Estrutura do Projeto

```bash
MagicFolder/
├── app/
│   ├── data/
│   │   ├── CardItem.kt          # Modelo de dados das cartas
│   │   ├── CardRepository.kt    # Camada de dados (CRUD local)
│   │
│   ├── ui/
│   │   ├── Screens.kt           # Telas principais (listagem, formulário, wishlist)
│   │
│   ├── vm/
│   │   ├── CardViewModel.kt     # Lógica e estados observáveis
│   │
│   ├── MainActivity.kt          # Configuração de navegação Compose
│   └── AndroidManifest.xml
│
├── build.gradle.kts
└── settings.gradle.kts
```

---

## 🧩 Tecnologias Utilizadas

| Categoria | Tecnologia |
|------------|-------------|
| Linguagem | **Kotlin 2.0** |
| Framework UI | **Jetpack Compose** |
| Design System | **Material 3 (Theme.Material3.DayNight.NoActionBar)** |
| Arquitetura | **MVVM** |
| Gerenciamento de estado | **ViewModel + MutableState** |
| Ferramentas | **Android Studio Giraffe / Koala** |

---

## ⚙️ Como Rodar o Projeto

1. **Clonar o repositório:**
   ```bash
   git clone https://github.com/biavoitechen/MagicFolder.git
Abrir no Android Studio

Vá em File → Open e selecione a pasta MagicFolder

Sincronizar o Gradle

O Android Studio fará isso automaticamente na abertura do projeto

Executar

Escolha um emulador (API 34+) ou seu celular físico com modo desenvolvedor ativado



Tela de Listagem	Tela de Formulário	Wishlist


🏷️ Licença

Este projeto é de uso acadêmico e livre para estudo.
© 2025 - MagicFolder Team
