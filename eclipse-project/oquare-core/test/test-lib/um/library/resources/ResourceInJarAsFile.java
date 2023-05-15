package um.library.resources;

import java.io.File;
import java.io.InputStream;

import um.library.files.FilesManagement;

public class ResourceInJarAsFile {

	public static File getResource(String resourceRelativePath) {

		// STEP 1: load the resource as an inputStream
		ClassLoader classloader = Thread.currentThread()
				.getContextClassLoader();
		InputStream rs = classloader.getResourceAsStream(resourceRelativePath);

		// STEP 2: copy the input stream as a temp file and return it
		if (rs != null) {
			return FilesManagement.inputStream2TmpFile(rs);
		} else {
			return null;
		}

	}

}
