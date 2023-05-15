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
public class Scale implements Serializable {

	private static final long serialVersionUID = 3097048451157532921L;
	
	protected Interval[] scale;

	@SuppressWarnings("unused")
	private Scale() {
	}
	
	/**
	 * @param interval1
	 * @param interval2
	 * @param interval3
	 * @param interval4
	 * @param interval5
	 */
	public Scale(Interval interval1, Interval interval2, Interval interval3,
			Interval interval4, Interval interval5) {

		if ((interval1 == null) || (interval2 == null) || (interval3 == null)
				|| (interval4 == null) || (interval5 == null))
			throw new IllegalArgumentException(
					"No se puede crear el objeto Scale. Uno o más argumentos son referencias a null.");

		scale = new Interval[5];

		scale[0] = interval1;
		scale[1] = interval2;
		scale[2] = interval3;
		scale[3] = interval4;
		scale[4] = interval5;

	}

	// TODO estudiar si lo que debo retornar es double o int

	/**
	 * @param value
	 * @return
	 */
	public double getScaledValue(double value) {

		for (int i = scale.length - 1; i >= 0; i--) {

			if (scale[i].valueBelongsTo(value)) {

				return i + 1;

			}

		}

		return 0;

	}

	/*
	 * (non-Javadoc)
	 * 
	 * @see java.lang.Object#toString()
	 */
	@Override
	public String toString() {
		return "1 " + scale[0] + "\n" +
			   "2 " + scale[1] + "\n" +
			   "3 " + scale[2] + "\n" +
			   "4 " + scale[3] + "\n" +
			   "5 " + scale[4] + "\n";
	}
	
	// GETTERS AND SETTERS
	
	@XmlElement
	public Interval[] getScale() {
		return scale;
	}
	
	public void setScale(Interval[] scale) {
		this.scale = scale;
	}

}
