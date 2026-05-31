# Zoo Digital — Atividade POO Java
# Organização e Abstração na Programação

Projeto Maven de cadastro e consulta de animais via CLI.


## Estrutura de Pacotes

```
br.edu.atitus.gabriel_granja.zoo_digital
├── animais/          → Classes concretas (Cachorro, Gato, Pato, etc.)
├── comportamentos/   → Interfaces (Corrida, Nado, Voo, Predacao, Escalada)
├── especies/         → Classes abstratas (Animal, Mamifero, Ave, Peixe, Reptil)
└── app/              → ZooDigitalApp (classe main / CLI)
```

## Animais implementados

| Grupo     | Animais                                             |
|-----------|-----------------------------------------------------|
| Mamíferos | Cachorro, Gato, Golfinho, Lobo, Morcego             |
| Aves      | Pato, Pinguim, Águia, Avestruz                      |
| Peixes    | Peixe-morcego, Traíra, Piranha, Tubarão             |
| Répteis   | Jacaré, Cobra Jararaca, Iguana, Tartaruga Marinha   |

## Comportamentos (Interfaces)

| Interface  | Animais que implementam                                        |
|------------|----------------------------------------------------------------|
| Corrida    | Cachorro, Gato, Lobo, Avestruz, Iguana                        |
| Nado       | Cachorro, Golfinho, Pato, Pinguim, Peixe-morcego, Traíra, Piranha, Tubarão, Jacaré, Iguana, Tartaruga |
| Voo        | Pato, Águia, Morcego                                          |
| Predacao   | Cachorro, Gato, Golfinho, Lobo, Morcego, Pinguim, Traíra, Piranha, Tubarão, Jacaré, Cobra Jararaca, Águia |
| Escalada   | Gato, Iguana (interface extra)                                |


## Conceitos POO demonstrados

- **Herança**: Animal → Mamifero/Ave/Peixe/Reptil → classes concretas
- **Polimorfismo**: `emitirSom()` e `comer()` sobrescritos em cada animal
- **Classes abstratas**: `Animal`, `Mamifero`, `Ave`, `Peixe`, `Reptil`
- **Interfaces**: `Corrida`, `Nado`, `Voo`, `Predacao`, `Escalada`
- **Método final**: `comer(String alimento)` em `Animal`
- **Sobrecarga**: `comer()` e `comer(String alimento)` em `Animal`
- **Atributo static**: `Animal.contador` e `Animal.getContador()`
- **Encapsulamento**: atributos `private`, acesso por getters/setters
- **Upcasting**: animais adicionados como `List<Animal>`
- **Downcasting seguro**: `instanceof` + pattern matching para listar por comportamento
- **Apache Commons Lang**: `StringUtils.capitalize()` e `StringUtils.isNotBlank()`
