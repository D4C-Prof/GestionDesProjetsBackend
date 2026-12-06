package tn.esprit.backend.dto;

import org.mapstruct.Mapper;
import org.mapstruct.ReportingPolicy;
import tn.esprit.backend.entity.Entreprise;
import tn.esprit.backend.entity.Equipe;
import tn.esprit.backend.entity.Projet;
import tn.esprit.backend.entity.ProjetDetaille;

import java.util.List;

@Mapper(componentModel = "spring", unmappedTargetPolicy = ReportingPolicy.IGNORE)
public interface IMapper {
    EntrepriseDTO toDTO(Entreprise e);
    Entreprise toEntity(EntrepriseDTO edto);
    List<EntrepriseDTO> eToDTOList(List<Entreprise> es);

    EquipeDTO toDTO(Equipe e);
    Equipe toEntity(EquipeDTO edto);
    List<EquipeDTO> eqToDTOList(List<Equipe> es);

    ProjetDTO toDTO(Projet p);
    Projet toEntity(ProjetDTO pdto);
    List<ProjetDTO> pToDTOList(List<Projet> ps);

    PrjDetailDTO toDTO(ProjetDetaille pd);
    ProjetDetaille toEntity(PrjDetailDTO pddto);
    List<PrjDetailDTO> pdToDTOList(List<ProjetDetaille> pds);
}
