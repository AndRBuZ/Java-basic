public abstract class PCModifierDecorator implements PC {
    protected PC pc;

    PCModifierDecorator(PC pc) {
        this.pc = pc;
    }
}
