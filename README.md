# NewsApp

NewsApp é um aplicativo Android moderno para leitura de notícias, desenvolvido com as tecnologias mais recentes do ecossistema Android. O aplicativo consome a News API para fornecer as últimas notícias de diversas categorias e fontes.

## 🚀 Funcionalidades

- **Feed de Notícias:** Visualize as principais manchetes do dia.
- **Explorar por Categoria:** Navegue por notícias de diferentes categorias como Tecnologia, Negócios, Entretenimento, etc.
- **Busca de Notícias:** Pesquise por termos específicos.
- **Detalhes do Artigo:** Leia o conteúdo completo (via WebView ou link) e veja detalhes do autor e fonte.
- **Favoritos:** Salve artigos para ler offline ou consultar mais tarde (armazenamento local).
- **Modo Escuro/Claro:** Suporte completo a temas, respeitando a preferência do usuário ou configuração manual.
- **Shimmer Effect:** Experiência de carregamento fluida com skeletons animáveis.

## 🛠 Tecnologias Utilizadas

- **Kotlin:** Linguagem principal do projeto.
- **Jetpack Compose:** UI declarativa moderna.
- **Material 3:** Design system seguindo as diretrizes mais recentes do Material Design.
- **Koin:** Injeção de dependência para maior modularidade e testabilidade.
- **Retrofit & OkHttp:** Comunicação com a API REST.
- **Kotlinx Serialization:** Serialização de dados JSON.
- **Room Database:** Persistência de dados local para favoritos.
- **Coil:** Carregamento e cache de imagens.
- **Navigation Compose:** Navegação robusta entre telas.
- **ViewModel & Flow:** Gerenciamento de estado reativo.

## 📦 Arquitetura

O projeto segue os princípios da **Clean Architecture** e o padrão **MVVM (Model-View-ViewModel)**, garantindo separação de preocupações e facilidade de manutenção:

- **Data:** Implementação de repositórios, serviços de rede e banco de dados local.
- **Domain:** Entidades de negócio e Use Cases.
- **Presentation:** ViewModels e UI Components (Screens/Composables).

## ⚙️ Configuração

Para rodar o projeto, você precisará de uma chave de API da [NewsAPI.org](https://newsapi.org/).

1. Clone o repositório.
2. Adicione sua API Key no arquivo de configuração apropriado (ou `local.properties` dependendo da implementação).
3. Sincronize o Gradle e execute no Android Studio.

---
Desenvolvido por Murilo Furlaneto.
