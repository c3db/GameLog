export class Platform {
  id: number;
  abbreviation: string;
  name: string;
  slug: string;
  platform_type: number;
  platform_logo: number;

  constructor(id: number, abbreviation: string, name: string, slug: string, platform_type: number, platform_logo: number) {
    this.id = id;
    this.abbreviation = abbreviation;
    this.name = name;
    this.slug = slug;
    this.platform_type = platform_type;
    this.platform_logo = platform_logo;
  }
}
