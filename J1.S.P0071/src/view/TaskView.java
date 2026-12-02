package view;

public class TaskView {

    private String displayContent = "";

    /**
     * Sets content to be displayed via class attribute.
     */
    public void setDisplayContent(String newDisplayContent) {
        // Assign view output through class attribute instead of render param.
        this.displayContent = newDisplayContent;
    }

    /**
     * Prints the stored display content once to the console.
     */
    public void render() {
        // Output the complete view content prepared by controller.
        System.out.println(this.displayContent);
    }
}
