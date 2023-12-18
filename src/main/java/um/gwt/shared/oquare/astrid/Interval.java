package um.gwt.shared.oquare.astrid;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

//TODO escribir documentacion
//TODO escribir junit
/**
 * @author franma
 *
 */
@XmlRootElement
public class Interval implements Serializable {

	private static final long serialVersionUID = -550238556607409276L;

	private EndpointStates leftEndpointState;

	private double leftEndpoint;
	private double rightEndpoint;

	private EndpointStates rightEndpointState;

	/**
	 * 
	 */
	public Interval() {

		this(EndpointStates.OPEN, 0, 0, EndpointStates.OPEN);

	}

	/**
	 * @param degenerateValue
	 */
	public Interval(double degenerateValue) {

		this(EndpointStates.CLOSED, degenerateValue, degenerateValue,
				EndpointStates.CLOSED);

	}

	/**
	 * @param rightEndpoint
	 * @param rightEndpointState
	 */
	public Interval(double rightEndpoint, EndpointStates rightEndpointState) {

		this(EndpointStates.INFINITE, 0, rightEndpoint, rightEndpointState);

	}

	/**
	 * @param leftEndpointState
	 * @param leftEndpoint
	 */
	public Interval(EndpointStates leftEndpointState, double leftEndpoint) {

		this(leftEndpointState, leftEndpoint, 0, EndpointStates.INFINITE);

	}

	/**
	 * @param leftEndpointState
	 * @param leftEndpoint
	 * @param rightEndpoint
	 * @param rightEndpointState
	 */
	public Interval(EndpointStates leftEndpointState, double leftEndpoint,
			double rightEndpoint, EndpointStates rightEndpointState) {

		if ((leftEndpoint > rightEndpoint)
				&& (leftEndpointState != EndpointStates.INFINITE)
				&& (rightEndpointState != EndpointStates.INFINITE))
			throw new IllegalArgumentException(
					"No se puede crear el objeto Interval. leftEndpoint es mayor que rightEndpoint y ninguno de los dos es infinito.");

		this.leftEndpointState = leftEndpointState;
		this.leftEndpoint = leftEndpoint;
		this.rightEndpoint = rightEndpoint;
		this.rightEndpointState = rightEndpointState;

	}

	/**
	 * @return the leftEndpoint
	 */
	@XmlElement
	public double getLeftEndpoint() {
		return this.leftEndpoint;
	}
	
	public void setLeftEndpoint(double leftEndpoint) {
		this.leftEndpoint = leftEndpoint;
	}

	/**
	 * @return the leftEndpointState
	 */
	@XmlElement
	public EndpointStates getLeftEndpointState() {
		return this.leftEndpointState;
	}
	
	public void setLeftEndpointState(EndpointStates leftEndpointState) {
		this.leftEndpointState = leftEndpointState;
	}

	/**
	 * @return the rightEndpoint
	 */
	@XmlElement
	public double getRightEndpoint() {
		return this.rightEndpoint;
	}
	
	public void setRightEndpoint(double rightEndpoint) {
		this.rightEndpoint = rightEndpoint;
	}

	/**
	 * @return the rightEndpointState
	 */
	@XmlElement
	public EndpointStates getRightEndpointState() {
		return this.rightEndpointState;
	}
	
	public void setRightEndpointState(EndpointStates rightEndpointState) {
		this.rightEndpointState = rightEndpointState;
	}

	/**
	 * @return
	 */
	public boolean isEmpty() {

		if ((this.leftEndpointState == EndpointStates.INFINITE)
				|| (this.rightEndpointState == EndpointStates.INFINITE)) {

			return false;

		} else if ((this.leftEndpoint == this.rightEndpoint)
				&& ((this.leftEndpointState == EndpointStates.OPEN) || (this.rightEndpointState == EndpointStates.OPEN))) {

			return true;

		} else {

			return false;

		}

	}

	/**
	 * @return
	 */
	public double lenght() {

		if (this.isEmpty()) {

			return Double.NaN;

		} else if ((this.leftEndpointState == EndpointStates.INFINITE)
				|| (this.rightEndpointState == EndpointStates.INFINITE)) {

			return Double.POSITIVE_INFINITY;

		} else {

			return this.rightEndpoint - this.leftEndpoint;

		}

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {

		String intervalString = null;

		switch (this.leftEndpointState) {
		case INFINITE:

			intervalString = "( -\u221e";
			break;

		case OPEN:

			intervalString = "( " + this.leftEndpoint;
			break;

		case CLOSED:

			intervalString = "[ " + this.leftEndpoint;
			break;

		}

		intervalString += " , ";

		switch (this.rightEndpointState) {
		case INFINITE:

			intervalString += "+\u221e )";
			break;

		case OPEN:

			intervalString += this.rightEndpoint + " )";
			break;

		case CLOSED:

			intervalString += this.rightEndpoint + " ]";
			break;

		}

		return intervalString;

	}

	/**
	 * @param value
	 * @return
	 */
	public boolean valueBelongsTo(double value) {

		if (this.leftEndpointState == EndpointStates.INFINITE) {

			if (this.rightEndpointState == EndpointStates.INFINITE) {

				return true;

			} else if (this.rightEndpointState == EndpointStates.OPEN) {

				return (value < this.rightEndpoint);

			} else { // if(this.rightEndpointState == EndpointStates.CLOSED)

				return (value <= this.rightEndpoint);

			}

		} else if (this.leftEndpointState == EndpointStates.OPEN) {

			if (this.rightEndpointState == EndpointStates.INFINITE) {

				return (value > this.leftEndpoint);

			} else if (this.rightEndpointState == EndpointStates.OPEN) {

				return ((value > this.leftEndpoint) && (value < this.rightEndpoint));

			} else { // if(this.rightEndpointState == EndpointStates.CLOSED)

				return ((value > this.leftEndpoint) && (value <= this.rightEndpoint));

			}

		} else { // if(this.leftEndpointState == EndpointStates.CLOSED)

			if (this.rightEndpointState == EndpointStates.INFINITE) {

				return (value >= this.leftEndpoint);

			} else if (this.rightEndpointState == EndpointStates.OPEN) {

				return ((value >= this.leftEndpoint) && (value < this.rightEndpoint));

			} else { // if(this.rightEndpointState == EndpointStates.CLOSED)

				return ((value >= this.leftEndpoint) && (value <= this.rightEndpoint));

			}

		}

	}

}
