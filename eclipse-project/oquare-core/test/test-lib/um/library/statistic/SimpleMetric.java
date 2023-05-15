package um.library.statistic;

import javax.xml.bind.annotation.XmlAttribute;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlRootElement
public class SimpleMetric<M> {

	private M value;
	private String name;
	
	protected SimpleMetric () {
		// Need in the children for convert to XML
	}
	
	public SimpleMetric(String name, M value) {
		this.value = value;
		this.name = name;
	}

	// GETTERS AND SETTERS
	
	@XmlAttribute
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}

	@XmlElement
	public M getValue() {
		return value;
	}

	public void setValue(M value) {
		this.value = value;
	}
	
	// TOSTRING...
	
	@Override
	public String toString() {
		String toReturn = name + ": " + value.toString();
		return toReturn;
	}

}
