/**
 * Token represents a single unit of GravityLang code.
 * Simpler version using String for type.
 */
public class Token {
    public String type;
    public String value;

    public Token(String type, String value) {
        this.type = type;
        this.value = value;
    }

    public void print() {
        System.out.println("Token: " + value + " -> " + type);
    }

    @Override
    public String toString() {
        return "Token{" + "type='" + type + '\'' + ", value='" + value + '\'' + '}';
    }
}
