package constants;

public final class Message {

    // Ngan khoi tao doi tuong Message
    private Message() {
    }

    public static final String MENU = """
            ==================== MENU ====================
            1. Input the information of 11 countries in East Asia
            2. Display the information of country you've just input
            3. Search the information of country by user-entered name
            4. Display the information of countries sorted name in ascending order
            5. Exit""";

    public static final String ENTER_CHOICE = "Enter your choice: ";
    public static final String ENTER_CODE = "Enter code of country: ";
    public static final String ENTER_NAME = "Enter name of country: ";
    public static final String ENTER_AREA = "Enter total Area: ";
    public static final String ENTER_TERRAIN = "Enter terrain of country: ";
    public static final String ENTER_SEARCH_NAME =
            "Enter the name you want to search for: ";

    public static final String TABLE_HEADER = String.format(
            "%-10s %-18s %-14s %-15s",
            "ID", "Name", "Total Area", "Terrain"
    );

    public static final String ADD_SUCCESS = "Add country successful!";
    public static final String EMPTY_INPUT = "Input cannot be empty!";
    public static final String INVALID_RANGE = "Value must be from %d to %d!";
    public static final String INVALID_NUMBER = "Invalid number!";
    public static final String POSITIVE_AREA = "Total area must be greater than 0!";
    public static final String MAX_LIMIT = "Maximum 11 East Asia countries reached!";
    public static final String DUPLICATE_CODE = "Country code already exists!";
    public static final String EMPTY_DATABASE = "Country list is empty!";
    public static final String COUNTRY_NOT_FOUND = "No matching country found!";
}
