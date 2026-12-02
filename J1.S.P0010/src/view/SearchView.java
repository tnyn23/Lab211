package view;

public class SearchView {

    private String displayContent = "";

    /**
     * Sets the formatted content to be rendered by the view.
     */
    public void setDisplayContent(String newDisplayContent) {
        // Receive output via class attribute instead of render parameter.
        this.displayContent = newDisplayContent;
    }

    /**
     * Renders the stored output content once to the console.
     */
    public void render() {
        // Print the complete content prepared by controller.
        System.out.println(this.displayContent);
    }
}
