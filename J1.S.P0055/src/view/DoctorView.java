package view;

public class DoctorView {

    private String displayContent = "";

    /**
     * Sets the formatted text to be rendered via class attribute.
     */
    public void setDisplayContent(String newDisplayContent) {
        // Receive view data through class field rather than render param.
        this.displayContent = newDisplayContent;
    }

    /**
     * Renders the stored content once to the console.
     */
    public void render() {
        // Print complete content prepared by controller.
        System.out.println(this.displayContent);
    }
}
