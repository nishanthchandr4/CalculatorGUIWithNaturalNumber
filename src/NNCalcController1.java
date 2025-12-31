import components.naturalnumber.NaturalNumber;
import components.naturalnumber.NaturalNumber2;

/**
 * Controller class.
 *
 * @author Nishanth
 */
public final class NNCalcController1 implements NNCalcController {

    /**
     * Model object.
     */
    private final NNCalcModel model;

    /**
     * View object.
     */
    private final NNCalcView view;

    /**
     * Useful constants.
     */
    private static final NaturalNumber TWO = new NaturalNumber2(2),
            INT_LIMIT = new NaturalNumber2(Integer.MAX_VALUE);

    /**
     * Updates this.view to display this.model, and to allow only operations
     * that are legal given this.model.
     *
     * @param model
     *            the model
     * @param view
     *            the view
     * @ensures [view has been updated to be consistent with model]
     */
    private static void updateViewToMatchModel(NNCalcModel model, NNCalcView view) {

        //get the inputs from model
        NaturalNumber top = model.top();
        NaturalNumber bottom = model.bottom();

        //view controls the Calculator
        view.updateTopDisplay(top);
        view.updateBottomDisplay(bottom);

        view.updateSubtractAllowed(bottom.compareTo(top) <= 0);
        view.updateDivideAllowed(!bottom.isZero());
        view.updateRootAllowed(
                bottom.compareTo(TWO) >= 0 && bottom.compareTo(INT_LIMIT) <= 0);
        view.updatePowerAllowed(bottom.compareTo(INT_LIMIT) <= 0);

    }

    /**
     * Constructor.
     *
     * @param model
     *            model to connect to
     * @param view
     *            view to connect to
     */
    public NNCalcController1(NNCalcModel model, NNCalcView view) {
        this.model = model;
        this.view = view;
        updateViewToMatchModel(model, view);
    }

    @Override
    public void processClearEvent() {
        /*
         * Get alias to bottom from model
         */
        NaturalNumber bottom = this.model.bottom();
        /*
         * Update model in response to this event
         */
        bottom.clear();
        /*
         * Update view to reflect changes in model
         */
        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processSwapEvent() {
        /*
         * Get aliases to top and bottom from model
         */
        NaturalNumber top = this.model.top();
        NaturalNumber bottom = this.model.bottom();
        /*
         * Update model in response to this event
         */
        NaturalNumber temp = top.newInstance();
        temp.transferFrom(top);
        top.transferFrom(bottom);
        bottom.transferFrom(temp);
        /*
         * Update view to reflect changes in model
         */
        updateViewToMatchModel(this.model, this.view);
    }

    @Override
    public void processEnterEvent() {

        this.model.top().copyFrom(this.model.bottom());
        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processAddEvent() {

        // store the answer in bottom and use the updateViewToMatchModel to match the requirement
        NaturalNumber temp = new NaturalNumber2(0);
        temp.copyFrom(this.model.bottom());

        temp.add(this.model.top());
        this.model.bottom().copyFrom(temp);
        this.model.top().clear();

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processSubtractEvent() {

        //store the answer in bottom and use the updateViewToMatchModel to match the requirement
        NaturalNumber temp = new NaturalNumber2();
        temp.copyFrom(this.model.top());
        temp.subtract(this.model.bottom());

        this.model.bottom().copyFrom(temp);
        this.model.top().clear();

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processMultiplyEvent() {

        //store the answer in multiply and use the updateViewToMatchModel to match the requirement
        NaturalNumber temp = new NaturalNumber2();
        temp.copyFrom(this.model.top());

        temp.multiply(this.model.bottom());
        this.model.bottom().copyFrom(temp);
        this.model.top().clear();

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processDivideEvent() {

        // TODO: fill in body

        //store the answer in bottom and use the updateViewToMatchModel to match the requirement
        NaturalNumber answer = new NaturalNumber2();

        answer.copyFrom(this.model.top());
        NaturalNumber remainder = answer.divide(this.model.bottom());

        this.model.bottom().copyFrom(answer);
        this.model.top().copyFrom(remainder);

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processPowerEvent() {

        //store the answer in bottom and use the updateViewToMatchModel to match the requirement
        this.model.top().power(this.model.bottom().toInt());

        this.model.bottom().copyFrom(this.model.top());
        this.model.top().clear();

        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processRootEvent() {

        //find the root and store in bottom and use the updateViewToMatchModel to match the requirement
        this.model.top().root(this.model.bottom().toInt());
        this.model.bottom().copyFrom(this.model.top());
        this.model.top().clear();
        updateViewToMatchModel(this.model, this.view);

    }

    @Override
    public void processAddNewDigitEvent(int digit) {

        // TODO: fill in body
// move the digits to the left and insert the new digit using multiplyBy10
        this.model.bottom().multiplyBy10(digit);
        updateViewToMatchModel(this.model, this.view);

    }

}
