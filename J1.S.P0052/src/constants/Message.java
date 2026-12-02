package constants;

public final class Message {

    public static final String MAIN_MENU =
            "================================MENU================================\n"
            + "1. Input the information of 11 countries in East Asia\n"
            + "2. Display the information of country you've just input\n"
            + "3. Search the information of country by user-entered name\n"
            + "4. Display the information of countries sorted name in ascending order\n"
            + "5. Exit\n"
            + "====================================================================";

    public static final String PROMPT_MENU_CHOICE = "Enter your choice: ";
    public static final String PROMPT_COUNTRY_CODE = "Enter code of country: ";
    public static final String PROMPT_COUNTRY_NAME = "Enter name of country: ";
    public static final String PROMPT_TOTAL_AREA = "Enter total Area: ";
    public static final String PROMPT_COUNTRY_TERRAIN = "Enter terrain of country: ";
    public static final String PROMPT_SEARCH_NAME = "Enter the name you want to search for: ";

    public static final String ERROR_EMPTY = "Input cannot be empty. Please try again.";
    public static final String ERROR_INT = "Input must be an integer. Please try again.";
    public static final String ERROR_DOUBLE = "Input must be a valid number. Please try again.";
    public static final String ERROR_MENU_RANGE =
            "Choice must be between 1 and 5. Please try again.";
    public static final String ERROR_POSITIVE_AREA =
            "Total area must be greater than 0. Please try again.";
    public static final String ERROR_MAX_COUNTRIES =
            "Cannot add more countries: maximum limit of 11 reached.";
    public static final String ERROR_DUPLICATE_CODE = "Country code already exists: ";
    public static final String ERROR_NULL_REQUEST = "Country input data cannot be null.";

    public static final String INFO_EMPTY_LIST = "No countries have been entered yet.";
    public static final String INFO_NO_SEARCH_RESULT = "No country matched the entered name.";
    public static final String SUCCESS_ADD_COUNTRY = "Country added successfully.";
    public static final String INFO_EXIT =
            "Exiting East Asia Countries Management Program. Goodbye!";

    public static final String HEADER_CODE = "ID";
    public static final String HEADER_NAME = "Name";
    public static final String HEADER_TOTAL_AREA = "Total Area";
    public static final String HEADER_TERRAIN = "Terrain";

    /**
     * Prevents instantiation of the message utility class.
     */
    private Message() {
        // Utility class constructor intentionally left empty.
    }
}
