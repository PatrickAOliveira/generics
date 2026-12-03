# Atividade Generics Java

Este projeto foi desenvolvido para praticar o uso de **Generics** em conjunto com **Orientação a Objetos (Classes Abstratas e Concretas)** e a **API de Collections** do Java.

## 🎯 Objetivos Implementados

- **Hierarquia de Classes:** Criação de uma classe abstrata base (`Carro`) definindo os atributos e comportamentos comuns a todos os veículos, estendida por classes concretas de marcas específicas (como `Honda`, `Toyota` e `Volkswagen`).
- **Coleção Genérica:** Implementação de uma lista/coleção tipada (`List<Carro>` e uso de _wildcards_ `<? extends Carro>`) capaz de armazenar e manipular instâncias de qualquer subtipo concreto de carro, garantindo segurança de tipos (_type-safety_) em tempo de compilação sem a necessidade de _casts_ manuais.
- **Organização Modular:** Separação das responsabilidades em pacotes distintos para entidades, gerenciamento da coleção e execução principal.
