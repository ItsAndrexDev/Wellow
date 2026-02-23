package org.andrxserver.wellow.database.schemas;


import jakarta.persistence.*;
import org.hibernate.type.descriptor.jdbc.TinyIntJdbcType;

@Entity
@Table(name = "todos")
public class ToDo {

    @Id
    @GeneratedValue(strategy = jakarta.persistence.GenerationType.IDENTITY)
    private int id;

    @Column(name = "owning_user", nullable = false)
    private int owningUser;

    @Column(name = "title", nullable = false)
    private String title;

    @Column(name = "description", nullable = false)
    private String description;

    @Column(name = "color", nullable = false)
    private TinyIntJdbcType color;

    @Column(name = "status", nullable = false)
    private TinyIntJdbcType status;

    public int getId() {return id;}

    public int getOwningUserId() {return owningUser;}
    public void setOwningUserId(int owningUser) {this.owningUser = owningUser;}

    public String getTitle() {return title;}
    public void setTitle(String title) {this.title = title;}

    public String getDescription() {return description;}
    public void setDescription(String description) {this.description = description;}

    public TinyIntJdbcType getColor() {return color;}
    public void setColor(TinyIntJdbcType color) {this.color = color;}

    public TinyIntJdbcType getStatus() {return status;}
    public void setStatus(TinyIntJdbcType status) {this.status = status;}

}
