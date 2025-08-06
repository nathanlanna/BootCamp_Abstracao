import java.time.LocalDate;

import com.abstracao_bootcamp.model.Bootcamp;
import com.abstracao_bootcamp.model.Curso;
import com.abstracao_bootcamp.model.Dev;
import com.abstracao_bootcamp.model.Mentoria;

public class Main2 {	
	public static void main(String args[]) {
		
		Curso cursoMaster = new Curso();
		cursoMaster.setTitulo("Master");
		cursoMaster.setDescricao("Principal curso da vida de um desenvolvedor");
		cursoMaster.setCargaHoraria(8);
		
		//System.out.println(cursoMaster.toString());
		
		Mentoria mentorada = new Mentoria();
		mentorada.setTitulo("Mentorada");
		mentorada.setDescricao("Mentoria para futuros desenvolvedores");
		mentorada.setData(LocalDate.now());
		
		Bootcamp boot = new Bootcamp();
		boot.setNome("Starter Pack Dev");
		boot.getConteudos().add(mentorada);
		boot.getConteudos().add(cursoMaster);
		
		Dev jorgeDev = new Dev();
		jorgeDev.setNome("Jorge Abreu");
		jorgeDev.inscreverBootcamp(boot);
		System.out.println("Cursos inscritos por Jorge:");
		jorgeDev.getConteudosInscritos().forEach(c-> System.out.println(c.getTitulo()));
		jorgeDev.progredir();
		jorgeDev.progredir();
		System.out.println("Cursos concluidos por Jorge:" + jorgeDev.getConteudosConcluidos());
		System.out.println("Cursos inscritos por Jorge:" + jorgeDev.getConteudosInscritos());
		System.out.println("XP: "+ jorgeDev.calcularTotalXp());
		
		Dev carlaDev = new Dev();
		carlaDev.setNome("Carla");
		carlaDev.inscreverBootcamp(boot);
		System.out.println("Cursos inscritos por Carla:");
		carlaDev.getConteudosInscritos().forEach(c-> System.out.println(c.getTitulo()));
		carlaDev.progredir();
		System.out.println("Cursos concluidos por Carla:" + carlaDev.getConteudosConcluidos());
		System.out.println("Cursos inscritos por Carla:" + carlaDev.getConteudosInscritos());
		System.out.println("XP: "+ carlaDev.calcularTotalXp());
		
		
	}
}