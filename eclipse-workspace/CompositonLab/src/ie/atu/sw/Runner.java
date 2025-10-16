package ie.atu.sw;

import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;


public class Runner {

	public static void main(String[] args)throws Exception {
	var algo = Algorithm.GZIP;
	var dir = Paths.get("backups");
	Files.createDirectories(dir);
	
	var files = List.of(
			new BackupFile("MarcusA." + algo.extension(), Files.readAllBytes(Path.of("MarcusA.txt"))),
			new BackupFile("artOfWar." + algo.extension(), Files.readAllBytes(Path.of("artOfWar.txt"))),
			new BackupFile("warandpeace." + algo.extension(), Files.readAllBytes(Path.of("warandpeace.txt")))
			);
	var compressor = new Compressor(Algorithm.GZIP);
	var task = new BackupTask(files, compressor, dir);
	task.execute();
}
}  