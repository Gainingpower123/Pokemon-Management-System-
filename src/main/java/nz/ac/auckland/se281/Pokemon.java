package nz.ac.auckland.se281;

// creating class so arraylist bags pokemon's with these sets of data which can be extracted
// using for each loop
public class Pokemon {
  private String pokemonName;
  private String rarityName;
  private String typeName;
  private String pokemonId;

  public Pokemon(String pokemonName, String rarityName, String typeName, String pokemonId) {
    this.pokemonName = pokemonName;
    this.rarityName = rarityName;
    this.typeName = typeName;
    this.pokemonId = pokemonId;
  }

  public String getPokemonName() {
    return this.pokemonName;
  }

  public String getRarityName() {
    return this.rarityName;
  }

  public String getTypeName() {
    return this.typeName;
  }

  public String getPokemonId() {
    return this.pokemonId;
  }
}
