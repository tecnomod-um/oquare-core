package um.gwt.shared.oquare.astrid;

import java.io.Serializable;

import javax.xml.bind.annotation.XmlRootElement;

// TODO escribir documentacion
/**
 * @author franma
 *
 */
@XmlRootElement
public enum EndpointStates implements Serializable{
	INFINITE, OPEN, CLOSED
}
