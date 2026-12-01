public class Button {
    private ClickListener listener;
    public void setClickListener(ClickListener listener) {
        this.listener = listener;
    }
    public void click() {
        this.listener.onClick();
    }
}