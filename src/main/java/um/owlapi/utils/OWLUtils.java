package um.owlapi.utils;

import java.io.File;
import java.io.IOException;
import java.nio.file.Path;

import org.semanticweb.owlapi.model.OWLOntologyIRIMapper;

public class OWLUtils {
	public static OWLOntologyIRIMapper getIRIMapper(String ontologyPath) {
		File ontologyFile = new File(ontologyPath);
		File parentFolder = ontologyFile.getParentFile();
		Path catalogPath = Path.of(parentFolder.getAbsolutePath(), "catalog-v001.xml");
		if (catalogPath.toFile().exists()) {
			try {
				return new CatalogXmlIRIMapper(catalogPath.toFile().getAbsolutePath());
			} catch (IOException e) {
				e.printStackTrace();
				return null;
			}
		}
		return null;
	}
}
