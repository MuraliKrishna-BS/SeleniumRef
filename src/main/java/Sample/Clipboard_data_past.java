package Sample;

import java.awt.Toolkit;
import java.awt.datatransfer.Clipboard;
import java.awt.datatransfer.DataFlavor;
import java.awt.datatransfer.UnsupportedFlavorException;
import java.io.IOException;

public class Clipboard_data_past {

	public static void main(String[] args) throws UnsupportedFlavorException, IOException {


		Clipboard cb = Toolkit.getDefaultToolkit().getSystemClipboard();
		Object ob=cb.getData(DataFlavor.stringFlavor);
		System.out.println("Cliboard value: "+ob);

	}

}
