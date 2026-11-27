
Drei wichtige Erkenntnisse aus diesem Code:

• Kein elif wie in Python: Genau wie in C++ schreibst du in Java immer else if.
• Logik wie in C++: Python nutzt englische Wörter (and, or, not),
  Java und C++ nutzen die Symbole &&, || und !.
• Listen (ArrayList): Das Gegenstück zur Python-list oder dem C++-std::vector ist 
  in Java die ArrayList.
  Eine Besonderheit in Java: In die spitzen Klammern <...> darf kein kleiner primitiver
  Typ wie int stehen, sondern immer die ausgeschriebene Wrapper-Klasse Integer (also ArrayList<Integer>).

    
Welcome to the VS Code Java world. Here is a guideline to help you get started to write Java code in Visual Studio Code.

## Folder Structure

The workspace contains two folders by default, where:

- `src`: the folder to maintain sources
- `lib`: the folder to maintain dependencies

Meanwhile, the compiled output files will be generated in the `bin` folder by default.

> If you want to customize the folder structure, open `.vscode/settings.json` and update the related settings there.

## Dependency Management

The `JAVA PROJECTS` view allows you to manage your dependencies. More details can be found [here](https://github.com/microsoft/vscode-java-dependency#manage-dependencies).
