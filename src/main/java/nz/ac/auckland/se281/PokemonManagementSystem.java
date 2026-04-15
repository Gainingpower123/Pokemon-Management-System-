package nz.ac.auckland.se281;

import java.util.ArrayList;

public class PokemonManagementSystem {
  // Setting the count to 0 by default as when pokemon created is called for the first time
  private int pokemonFireTypes = 0;
  private int pokemonWaterTypes = 0;
  private int pokemonGrassTypes = 0;
  private int pokemonElectricTypes = 0;

  // Array List to store the Pokemon types
  private ArrayList<Pokemon> pokemonList = new ArrayList<Pokemon>();
  // Array List to store the pokemon's that have been matched.
  private ArrayList<Pokemon> pokemonMatchedList = new ArrayList<Pokemon>();

  // Counts the pokemon types and returns the specific number depending on the
  // pokemon type created
  public int countPokemonTypes(String typeNameUpdated) {
    // The names types can only be within range of enum constants and return a
    // specific value
    switch (typeNameUpdated) {
      case "Fire":
        pokemonFireTypes++;
        return pokemonFireTypes;
      case "Water":
        pokemonWaterTypes++;
        return pokemonWaterTypes;
      case "Grass":
        pokemonGrassTypes++;
        return pokemonGrassTypes;
      case "Electric":
        pokemonElectricTypes++;
        return pokemonElectricTypes;
      default:
        // 0 means error usually but shouldn't ever go into this as the first
        // if statement from create pokemon handles it
        return 0;
    }
  }

  public void addToSearchList(String keyword) {
    // Checking for keyword and trying to extract it's unabbreviated form and it can go
    // into any one of the 4 for loops and get it's full form
    // The for loops goes through the array List to check if any pokemons have or contain that
    // name and extract the unabbreviated form

    // handling null pointer exception
    if (keyword == null || keyword.trim().isEmpty()) {
      // simply breaking out
      System.out.println("Invalid keyword");
      return;
    }

    // reducing the number of times we are calling the function to lower case and we are making both
    // the characteristic we are searching against and the keyword with lower case so no case
    // sensitivity
    // problems
    keyword = keyword.toLowerCase();

    // checking from the pokemon list which conditions are satisfied
    for (Pokemon pokemon : pokemonList) {

      // as long as a substring which is an ordered sequence of characters
      // is part of the pokemon entries in array list it is going to satisfy the conditions
      // and it only goes into one type of condition based on the keyword and add it to the
      // pokemonMatchedList

      // Concept : Anything String.contains(arguments) checks the argument agsinst the String
      if (pokemon.getPokemonName().toLowerCase().contains(keyword)) {

        // Instead of returning it it adds that data to the pokemonSearchList and every pokemon
        // with this specific substring can be added to the list and adds all to the search list
        // as there could be multiple pokemon's which contain this keyword
        pokemonMatchedList.add(pokemon);

      } else if (pokemon.getTypeName().toLowerCase().contains(keyword)) {

        pokemonMatchedList.add(pokemon);

      } else if (pokemon.getRarityName().toLowerCase().contains(keyword)) {

        pokemonMatchedList.add(pokemon);

      } else if (pokemon.getPokemonId().toLowerCase().contains(keyword)) {
        // so works for 001
        pokemonMatchedList.add(pokemon);
      }
    }
  }

  // Formatting a pokemon Found statement to reuse
  public void printPokemonFound(int count) {
    // making a string version of count to get the specific number if count exceeds 2
    String countString = Integer.toString(count);
    // have null pointer exceptions as string's entered
    if (count == 0) {
      MessageCli.POKEMON_FOUND.printMessage("are", "no", ".");
    } else if (count == 1) {
      MessageCli.POKEMON_FOUND.printMessage("is", "1", ":");
    } else if (count >= 2) {
      MessageCli.POKEMON_FOUND.printMessage("are", countString, ":");
    }
  }

  // pokemon matches is the keyword being passed in and it can be either
  // the pokemon name, type, rarity or Id
  // simply print takes in no input and output and works for anything but * , null pointer exception
  // handle
  // not needed as no inputs taken in by method
  public void printAllMatching() {
    // getting the number of matching pokemons
    int count = pokemonMatchedList.size();
    // nulls or actually 0 is the only case which is handled by
    // giving to formatter to make a decision on how many of these characteristics are found
    printPokemonFound(count);
    // the conditions satisfied by the keyword is in the pokemon Matched List which only took
    // in the 4 different cases and now we are simply printing them all as they previously
    // have been checked in addToSearchList so should loop through pokemonMatchedList
    for (Pokemon pokemon : pokemonMatchedList) {
      MessageCli.POKEMON_ENTRY.printMessage(
          pokemon.getPokemonName(),
          pokemon.getRarityName(),
          pokemon.getTypeName(),
          pokemon.getPokemonId());
    }
  }

  // Do not change the parameters of the constructor
  public PokemonManagementSystem() {}

  // ── Task 1: Search & Create Pokemon ─────────────────────────────────

  public void searchPokemon(String keyword) {
    // resetting the matchedArrayList for each search as each time a person could search differently
    // so previous inputs/test cases aren't affected by this
    pokemonMatchedList.clear();

    // handling null pointer exception
    if (keyword == null || keyword.isEmpty()) {
      // return nothing and print before it
      System.out.println("Invalid keyword");
      // returning nothing
      return;
    }

    // first removing spaces and updating the keyword which can be pokemon name or type
    // or rarity or Id only trimming once it isn't a null pointer exception
    keyword = keyword.trim();

    // relying on keyword
    if (!keyword.equals("*")) {
      // adding whatever pokemon's in the created array list match the keyword with those 4 specific
      // characteristics
      addToSearchList(keyword);
      // printing all matching will simply print out whatever is in the search matched array list
      printAllMatching();
      return;
    }

    // so if it's null pointer, neither the 4 characteristics then it has to be  "*" only
    // hence we use pokemonList not pokemonMatchedList as we want everything, and pokemonMatchedList
    // isn't,
    // Thoughts of edge case: method as search can only search and there is only one way it executes
    // so
    // new things are added while program is running unless we create something more then
    // search again where we again have the keyword going through same process again -
    // but check updating the count token to the array list size so all are printed

    int count = pokemonList.size();
    // display message using formatter sending in count
    printPokemonFound(count);
    // Finally displaying all the pokemon in the pokemon list using for each loop
    // and automatically finishes
    for (Pokemon pokemon : pokemonList) {
      MessageCli.POKEMON_ENTRY.printMessage(
          pokemon.getPokemonName(),
          pokemon.getRarityName(),
          pokemon.getTypeName(),
          pokemon.getPokemonId());
    }
  }

  public void createPokemon(String pokemonName, String typeName, String rarityName) {
    // rarityValid acts as a switch and is by default false and reset for each time
    // the method is called
    boolean rarityValid = false;

    // updating variable so surrounding spaces not counted
    pokemonName = pokemonName.trim();

    // Creating abbreviations and the three digit number for the pokemonId
    String nameAbbrev = pokemonName.substring(0, 3).toUpperCase();
    String rarityInitial = rarityName.substring(0, 1).toUpperCase();

    // This condition checks the pokemon name is within range of 3 and 10 characters long
    if (pokemonName.length() >= 3 && pokemonName.length() <= 10) {
      // Checks whether within range of enum constants related to pokemon rarity from
      // characterestics file and use getters and ignores case to match with user's input.
      for (Characteristics.Rarity rarity : Characteristics.Rarity.values()) {
        // Checking if the rarity name by user input is within the enum constants of rarity
        // and if in range changing to true
        if (rarity.getName().equalsIgnoreCase(rarityName)) {
          rarityValid = true;
          break; // once it is true just break out of for loop
        }
      }

      // Checking for rarity not being valid running all through all enum constants rarity
      // from characteristics file
      if (rarityValid == false) {
        MessageCli.POKEMON_NOT_CREATED_INVALID_RARITY.printMessage(rarityName);
        return;
      }

      for (Pokemon pokemon : pokemonList) {
        // Checks for each pokemon's name, and rarity if exactly same as
        // user's pokemon name and rarity name and then produce error and returns
        // if not finishes for each loop and goes down to check the type and add into system
        // not .contains() and case sensitive so both lower case
        if (pokemon.getPokemonName().equalsIgnoreCase(pokemonName)
            && pokemon.getRarityName().equalsIgnoreCase(rarityName)) {
          MessageCli.POKEMON_NOT_CREATED_ALREADY_EXISTS.printMessage(pokemonName, rarityName);
          return;
        }
      }
      // Checks whether within range of enum constants related to pokemon type from
      // characterestics file and use getters and ignores case to match with user's input.
      for (Characteristics.PokemonType typeConstant : Characteristics.PokemonType.values()) {
        if (typeConstant.getTypeName().equalsIgnoreCase(typeName)
            || typeConstant.getTypeAbbreviation().equalsIgnoreCase(typeName)) {

          // This string stores the actual enum constant's unabbreviated version of typeName
          String typeNameUpdated = typeConstant.toString();

          // calling upon function and we want it to return the count of that type we currently
          // passed in and returns that specific type which is stored in currentPokemonTypeCount
          int currentPokemonTypeCount = countPokemonTypes(typeNameUpdated);
          String threeDigitNumber = String.format("%03d", currentPokemonTypeCount);
          String pokemonId = nameAbbrev + "-" + rarityInitial + "-" + threeDigitNumber;

          // only adds to array list which stores type pokemon with the four data inputs
          // and sends typeNameUpdated once successfully checking the above for and if conditions
          pokemonList.add(new Pokemon(pokemonName, rarityName, typeNameUpdated, pokemonId));
          MessageCli.POKEMON_CREATED.printMessage(
              pokemonName, rarityName, typeNameUpdated, pokemonId);
          return;
        }
      }
      // after exhausting all options then the user input has to be invalid
      MessageCli.POKEMON_NOT_CREATED_INVALID_TYPE.printMessage(typeName);
      // automatically exits by finishing of if loop and any contents after if loop
    } else {
      MessageCli.POKEMON_NOT_CREATED_INVALID_POKEMON_NAME.printMessage(pokemonName);
    }
  }

  // ── Task 2: Evolutions ──────────────────────────────────────────────

  public void viewEvolutions(String pokemonId) {
    // TODO implement
  }

  public void createEvolution(String evolutionName, String evolutionType, String pokemonId) {
    // TODO implement
  }

  public void searchEvolutions(String keyword) {
    // TODO implement
  }

  // ── Task 3: Actions ─────────────────────────────────────────────────

  public void addAttackAction(String evolutionId, String[] options) {
    // TODO implement
  }

  public void addHealAction(String evolutionId, String[] options) {
    // TODO implement
  }

  public void addEffectAction(String evolutionId, String[] options) {
    // TODO implement
  }

  public void displayActions(String evolutionId) {
    // TODO implement
  }

  public void displayStrongestEvolutions() {
    // TODO implement
  }

  public void displayActionText(String actionId) {
    // TODO implement
  }
}
