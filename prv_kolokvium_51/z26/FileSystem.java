package z26;

import java.time.LocalDateTime;
import java.util.*;
import java.util.stream.Collectors;

public class FileSystem {
    private List<File> lista_files;
    private Map<Character,List<File>> map_folderi_so_files;

    public FileSystem() {
        this.lista_files=new ArrayList<>();
        this.map_folderi_so_files=new TreeMap<>();
    }

    public void addFile(char folder, String name, int size, LocalDateTime createdAt){
        File nov_file=new File(name,size,createdAt,folder);
        lista_files.add(nov_file);

        map_folderi_so_files
                .computeIfAbsent(folder, k -> new ArrayList<>())
                .add(nov_file);

//        if (map_folderi_so_files.get(folder)==null){
//            List<File> lista=new ArrayList<>();
//            lista.add(nov_file);
//            map_folderi_so_files.putIfAbsent(folder,lista);
//        }
//        else
//            map_folderi_so_files.put(folder,map_folderi_so_files.get(folder).add(nov_file));

//        lista_files.stream().forEach(file-> System.out.println(file));
//        for (Character f:map_folderi_so_files.keySet()){
//            System.out.println(f+": "+map_folderi_so_files.get(f));
//        }
    }

    public List<File> findAllHiddenFilesWithSizeLessThen(int size){
        return lista_files.stream().sorted().filter(file->file.getName().startsWith(".")||file.getFolder()=='.' && file.getSize()<size).collect(Collectors.toList());
    }

    public int totalSizeOfFilesFromFolders(List<Character> folders){
        return (int)lista_files.stream().filter(file->folders.contains(file.getFolder())).mapToLong(file -> file.getSize()).sum();
    }

    public Map<Integer, Set<File>> byYear(){
        return lista_files.stream().sorted().collect(Collectors.groupingBy(
                file -> file.getVreme_kreiranje().getYear(),
                TreeMap::new,
                Collectors.toCollection(TreeSet::new)
        ));
    }

    public Map<String, Long> sizeByMonthAndDay(){
        return lista_files.stream().sorted().collect(Collectors.groupingBy(
                file -> String.format("%s - %d",file.getVreme_kreiranje().getMonth(),file.getVreme_kreiranje().getDayOfMonth()),
                TreeMap::new,
                Collectors.summingLong(file->file.getSize())

        ));
    }
}
